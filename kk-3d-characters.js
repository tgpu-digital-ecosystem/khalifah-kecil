import * as THREE from 'three';
import { RoomEnvironment } from 'three/addons/environments/RoomEnvironment.js';

const REDUCED_MOTION = typeof window !== 'undefined' && window.matchMedia && window.matchMedia('(prefers-reduced-motion: reduce)').matches;

function detectSoftwareGl(gl) {
  try {
    const ext = gl.getExtension('WEBGL_debug_renderer_info');
    if (ext) {
      const r = String(gl.getParameter(ext.UNMASKED_RENDERER_WEBGL) || '');
      if (/SwiftShader|llvmpipe|Software|WARP/i.test(r)) return true;
    }
  } catch {}
  return false;
}

function makeRenderer(container, width, height) {
  const renderer = new THREE.WebGLRenderer({
    antialias: true,
    alpha: true,
    powerPreference: 'high-performance'
  });
  const gl = renderer.getContext();
  const isSoft = detectSoftwareGl(gl);
  renderer.setPixelRatio(isSoft ? 1 : Math.min(window.devicePixelRatio || 1, 2));
  renderer.setSize(width, height, false);
  renderer.outputColorSpace = THREE.SRGBColorSpace;
  renderer.toneMapping = THREE.ACESFilmicToneMapping;
  renderer.toneMappingExposure = 1.08;
  renderer.shadowMap.enabled = !isSoft;
  if (!isSoft) renderer.shadowMap.type = THREE.PCFSoftShadowMap;
  renderer.domElement.style.display = 'block';
  renderer.domElement.style.width = '100%';
  renderer.domElement.style.height = '100%';
  container.appendChild(renderer.domElement);
  return { renderer, gl, isSoft };
}

function createScheduler(gl, isSoft, renderFn) {
  let rafId = 0;
  let running = false;
  let timerId = 0;
  const start = performance.now();

  function frame(now) {
    if (!running) return;
    const t = (now - start) * 0.001;
    renderFn(t);
    if (REDUCED_MOTION) {
      running = false;
      return;
    }
    if (isSoft) {
      try { gl.finish(); } catch {}
      timerId = window.setTimeout(() => {
        if (running) rafId = window.requestAnimationFrame(frame);
      }, 28);
    } else {
      rafId = window.requestAnimationFrame(frame);
    }
  }

  return {
    start() {
      if (running) return;
      running = true;
      rafId = window.requestAnimationFrame(frame);
    },
    stop() {
      running = false;
      if (rafId) window.cancelAnimationFrame(rafId);
      if (timerId) window.clearTimeout(timerId);
      rafId = 0;
      timerId = 0;
    },
    renderOnce() {
      renderFn(0);
    }
  };
}

function makeKnitTexture(hexBase, hexStripe, renderer, vertical = true) {
  const c = document.createElement('canvas');
  c.width = 256;
  c.height = 256;
  const ctx = c.getContext('2d');
  ctx.fillStyle = hexBase;
  ctx.fillRect(0, 0, 256, 256);

  const step = 16;
  for (let i = 0; i < 256; i += step) {
    ctx.fillStyle = hexStripe;
    ctx.globalAlpha = 0.24;
    if (vertical) ctx.fillRect(i, 0, 5, 256);
    else ctx.fillRect(0, i, 256, 5);
  }
  ctx.globalAlpha = 0.14;
  for (let y = 0; y < 256; y += 8) {
    for (let x = 0; x < 256; x += 8) {
      ctx.fillStyle = ((x + y) / 8) % 2 === 0 ? '#ffffff' : '#000000';
      ctx.beginPath();
      ctx.arc(x + 4, y + 4, 1.3, 0, Math.PI * 2);
      ctx.fill();
    }
  }
  ctx.globalAlpha = 1;
  const tex = new THREE.CanvasTexture(c);
  tex.colorSpace = THREE.SRGBColorSpace;
  tex.wrapS = THREE.RepeatWrapping;
  tex.wrapT = THREE.RepeatWrapping;
  tex.repeat.set(2, 2);
  if (renderer) tex.anisotropy = Math.min(8, renderer.capabilities.getMaxAnisotropy());
  return tex;
}

function makeFeltTexture(hexBase, hexFleck, renderer) {
  const c = document.createElement('canvas');
  c.width = 256;
  c.height = 256;
  const ctx = c.getContext('2d');
  ctx.fillStyle = hexBase;
  ctx.fillRect(0, 0, 256, 256);
  let seed = 42;
  const rand = () => {
    seed = (seed * 1664525 + 1013904223) % 4294967296;
    return seed / 4294967296;
  };
  for (let i = 0; i < 950; i++) {
    ctx.fillStyle = rand() > 0.5 ? hexFleck : '#ffffff';
    ctx.globalAlpha = 0.06 + rand() * 0.08;
    const x = rand() * 256;
    const y = rand() * 256;
    const len = 3 + rand() * 7;
    const ang = rand() * Math.PI * 2;
    ctx.beginPath();
    ctx.moveTo(x, y);
    ctx.lineTo(x + Math.cos(ang) * len, y + Math.sin(ang) * len);
    ctx.lineWidth = 1.1;
    ctx.strokeStyle = ctx.fillStyle;
    ctx.stroke();
  }
  ctx.globalAlpha = 1;
  const tex = new THREE.CanvasTexture(c);
  tex.colorSpace = THREE.SRGBColorSpace;
  tex.wrapS = THREE.RepeatWrapping;
  tex.wrapT = THREE.RepeatWrapping;
  tex.repeat.set(2, 2);
  if (renderer) tex.anisotropy = Math.min(8, renderer.capabilities.getMaxAnisotropy());
  return tex;
}

function makeBarkTexture(renderer) {
  const c = document.createElement('canvas');
  c.width = 256;
  c.height = 256;
  const ctx = c.getContext('2d');
  const grad = ctx.createLinearGradient(0, 0, 0, 256);
  grad.addColorStop(0, '#6d4726');
  grad.addColorStop(0.5, '#865831');
  grad.addColorStop(1, '#58371c');
  ctx.fillStyle = grad;
  ctx.fillRect(0, 0, 256, 256);
  for (let y = 0; y < 256; y += 6) {
    ctx.fillStyle = y % 12 === 0 ? '#4b2d15' : '#9c6c3f';
    ctx.globalAlpha = 0.25;
    ctx.fillRect(0, y, 256, 2.5);
  }
  ctx.globalAlpha = 1;
  const tex = new THREE.CanvasTexture(c);
  tex.colorSpace = THREE.SRGBColorSpace;
  tex.wrapS = THREE.RepeatWrapping;
  tex.wrapT = THREE.RepeatWrapping;
  tex.repeat.set(4, 1);
  if (renderer) tex.anisotropy = Math.min(8, renderer.capabilities.getMaxAnisotropy());
  return tex;
}

function makeContactShadowTexture() {
  const c = document.createElement('canvas');
  c.width = 128;
  c.height = 128;
  const ctx = c.getContext('2d');
  const g = ctx.createRadialGradient(64, 64, 8, 64, 64, 60);
  g.addColorStop(0, 'rgba(20,20,20,0.38)');
  g.addColorStop(0.55, 'rgba(20,20,20,0.14)');
  g.addColorStop(1, 'rgba(20,20,20,0)');
  ctx.fillStyle = g;
  ctx.fillRect(0, 0, 128, 128);
  const tex = new THREE.CanvasTexture(c);
  tex.colorSpace = THREE.SRGBColorSpace;
  return tex;
}

function addGlossyEyes(parent, xOffset, y, z, radius = 0.055) {
  const eyeMat = new THREE.MeshStandardMaterial({
    color: 0x121212,
    roughness: 0.14,
    metalness: 0.1
  });
  const glintMat = new THREE.MeshBasicMaterial({ color: 0xffffff });
  const eyeGeo = new THREE.SphereGeometry(radius, 16, 16);
  const glintGeo = new THREE.SphereGeometry(radius * 0.34, 10, 10);

  [-xOffset, xOffset].forEach(x => {
    const eye = new THREE.Mesh(eyeGeo, eyeMat);
    eye.position.set(x, y, z);
    parent.add(eye);
    const glint = new THREE.Mesh(glintGeo, glintMat);
    glint.position.set(x - radius * 0.3, y + radius * 0.34, z + radius * 0.78);
    parent.add(glint);
  });
}

function buildSkyMascot(renderer) {
  const root = new THREE.Group();
  root.userData.missionId = 'sky';
  const knitTex = makeKnitTexture('#b796d9', '#dfc8f7', renderer, true);
  const mat = new THREE.MeshStandardMaterial({
    map: knitTex,
    roughness: 0.84,
    metalness: 0.02
  });
  const trimMat = new THREE.MeshStandardMaterial({
    color: 0x9977bf,
    roughness: 0.88,
    metalness: 0.0
  });

  // Arch curve body
  const curve = new THREE.CatmullRomCurve3([
    new THREE.Vector3(-0.42, 0.04, 0),
    new THREE.Vector3(-0.36, 0.62, 0),
    new THREE.Vector3(0, 0.92, 0),
    new THREE.Vector3(0.36, 0.62, 0),
    new THREE.Vector3(0.42, 0.04, 0)
  ]);
  const archGeo = new THREE.TubeGeometry(curve, 32, 0.21, 18, false);
  const arch = new THREE.Mesh(archGeo, mat);
  arch.castShadow = true;
  arch.receiveShadow = true;
  root.add(arch);

  // Rounded feet caps flush at y=0
  const capGeo = new THREE.SphereGeometry(0.21, 18, 14);
  capGeo.scale(1, 0.45, 1);
  [-0.42, 0.42].forEach(x => {
    const cap = new THREE.Mesh(capGeo, trimMat);
    cap.position.set(x, 0.06, 0);
    cap.castShadow = true;
    root.add(cap);
  });

  // Decorative knit rib rings
  const ringGeo = new THREE.TorusGeometry(0.215, 0.018, 8, 24);
  [-0.36, 0.36].forEach((x, idx) => {
    const r = new THREE.Mesh(ringGeo, trimMat);
    r.position.set(x, 0.38, 0);
    r.rotation.x = Math.PI * 0.5;
    r.rotation.y = idx === 0 ? 0.16 : -0.16;
    root.add(r);
  });

  // Mini wing fins
  const wingGeo = new THREE.ConeGeometry(0.11, 0.24, 12);
  [-1, 1].forEach(side => {
    const wing = new THREE.Mesh(wingGeo, trimMat);
    wing.position.set(side * 0.54, 0.56, -0.02);
    wing.rotation.z = -side * 1.15;
    root.add(wing);
  });

  addGlossyEyes(root, 0.095, 0.88, 0.19, 0.05);
  return root;
}

function buildOceanMascot(renderer) {
  const root = new THREE.Group();
  root.userData.missionId = 'ocean';
  const feltTex = makeFeltTexture('#9fb090', '#bdcbb0', renderer);
  const mat = new THREE.MeshStandardMaterial({
    map: feltTex,
    roughness: 0.86,
    metalness: 0.02
  });
  const seamMat = new THREE.MeshStandardMaterial({
    color: 0x768966,
    roughness: 0.9,
    metalness: 0.0
  });

  // Rounded soft pyramid body using beveled shape extruded or 4-sided cone + dome base
  const coneGeo = new THREE.ConeGeometry(0.56, 0.96, 4, 1);
  coneGeo.rotateY(Math.PI * 0.25);
  const body = new THREE.Mesh(coneGeo, mat);
  body.position.y = 0.48;
  body.scale.set(1.06, 0.96, 0.84);
  body.castShadow = true;
  body.receiveShadow = true;
  root.add(body);

  // Rounded base cushion
  const baseGeo = new THREE.SphereGeometry(0.47, 20, 14);
  baseGeo.scale(1.06, 0.28, 0.86);
  const base = new THREE.Mesh(baseGeo, mat);
  base.position.y = 0.12;
  base.castShadow = true;
  root.add(base);

  // Soft apex tip
  const tipGeo = new THREE.SphereGeometry(0.11, 14, 14);
  const tip = new THREE.Mesh(tipGeo, mat);
  tip.position.y = 0.92;
  root.add(tip);

  // Stitched belt ridge
  const bandGeo = new THREE.BoxGeometry(0.68, 0.045, 0.54);
  const band = new THREE.Mesh(bandGeo, seamMat);
  band.position.y = 0.34;
  root.add(band);

  addGlossyEyes(root, 0.085, 0.48, 0.27, 0.048);
  return root;
}

function buildPowerMascot(renderer) {
  const root = new THREE.Group();
  root.userData.missionId = 'power';
  const knitTex = makeKnitTexture('#f2b82e', '#fae08c', renderer, false);
  const mat = new THREE.MeshStandardMaterial({
    map: knitTex,
    roughness: 0.82,
    metalness: 0.02
  });
  const beltMat = new THREE.MeshStandardMaterial({
    color: 0xd09412,
    roughness: 0.85,
    metalness: 0.02
  });

  // 5-pointed rounded star shape
  const shape = new THREE.Shape();
  const points = 5;
  const outerR = 0.52;
  const innerR = 0.27;
  for (let i = 0; i < points * 2; i++) {
    const r = i % 2 === 0 ? outerR : innerR;
    const ang = (i * Math.PI) / points + Math.PI * 0.5;
    const x = Math.cos(ang) * r;
    const y = Math.sin(ang) * r;
    if (i === 0) shape.moveTo(x, y);
    else shape.lineTo(x, y);
  }
  shape.closePath();

  const extrudeGeo = new THREE.ExtrudeGeometry(shape, {
    depth: 0.22,
    bevelEnabled: true,
    bevelSegments: 5,
    steps: 1,
    bevelSize: 0.11,
    bevelThickness: 0.11
  });
  extrudeGeo.center();
  const star = new THREE.Mesh(extrudeGeo, mat);
  star.position.y = 0.56;
  star.castShadow = true;
  star.receiveShadow = true;
  root.add(star);

  // Subtle belt ribbon across torso
  const beltGeo = new THREE.TorusGeometry(0.24, 0.032, 10, 24);
  beltGeo.scale(1.18, 0.42, 0.9);
  const belt = new THREE.Mesh(beltGeo, beltMat);
  belt.position.set(0, 0.42, 0);
  belt.rotation.x = Math.PI * 0.5;
  root.add(belt);

  addGlossyEyes(root, 0.085, 0.62, 0.22, 0.05);
  return root;
}

function buildNatureMascot(renderer) {
  const root = new THREE.Group();
  root.userData.missionId = 'nature';
  const knitTex = makeKnitTexture('#1d4d8f', '#316ab8', renderer, false);
  const mat = new THREE.MeshStandardMaterial({
    map: knitTex,
    roughness: 0.85,
    metalness: 0.03
  });
  const beltMat = new THREE.MeshStandardMaterial({
    color: 0x2a62ad,
    roughness: 0.78,
    metalness: 0.04
  });
  const leafMat = new THREE.MeshStandardMaterial({
    color: 0x7ac346,
    roughness: 0.58,
    metalness: 0.02
  });

  // Cylinder torso with rounded ends
  const bodyGeo = new THREE.CapsuleGeometry(0.29, 0.68, 12, 24);
  const body = new THREE.Mesh(bodyGeo, mat);
  body.position.y = 0.62;
  body.castShadow = true;
  body.receiveShadow = true;
  root.add(body);

  // Flat base ring
  const baseGeo = new THREE.CylinderGeometry(0.28, 0.3, 0.14, 24);
  const base = new THREE.Mesh(baseGeo, mat);
  base.position.y = 0.07;
  base.castShadow = true;
  root.add(base);

  // Woven waist belt
  const beltGeo = new THREE.CylinderGeometry(0.32, 0.32, 0.16, 24);
  const belt = new THREE.Mesh(beltGeo, beltMat);
  belt.position.y = 0.48;
  belt.castShadow = true;
  root.add(belt);

  // Side adventure pack
  const packGeo = new THREE.CapsuleGeometry(0.11, 0.24, 8, 14);
  const pack = new THREE.Mesh(packGeo, beltMat);
  pack.position.set(0.32, 0.52, -0.02);
  pack.castShadow = true;
  root.add(pack);

  // Cute leaf sprout on top
  const stemGeo = new THREE.CylinderGeometry(0.018, 0.024, 0.14, 8);
  const stem = new THREE.Mesh(stemGeo, leafMat);
  stem.position.set(0, 1.28, 0);
  root.add(stem);

  const leafGeo = new THREE.SphereGeometry(0.08, 10, 10);
  leafGeo.scale(1.4, 0.35, 0.7);
  const leaf = new THREE.Mesh(leafGeo, leafMat);
  leaf.position.set(0.08, 1.34, 0);
  leaf.rotation.z = 0.35;
  root.add(leaf);

  addGlossyEyes(root, 0.085, 0.82, 0.28, 0.048);
  return root;
}

function buildHomeMascot(renderer) {
  const root = new THREE.Group();
  root.userData.missionId = 'home';
  const feltTex = makeFeltTexture('#d93326', '#f26b5e', renderer);
  const mat = new THREE.MeshStandardMaterial({
    map: feltTex,
    roughness: 0.88,
    metalness: 0.02
  });
  const darkMat = new THREE.MeshStandardMaterial({
    color: 0x1a1817,
    roughness: 0.42,
    metalness: 0.18
  });
  const chromeMat = new THREE.MeshStandardMaterial({
    color: 0x5c6370,
    roughness: 0.24,
    metalness: 0.85
  });
  const lensMat = new THREE.MeshStandardMaterial({
    color: 0x0e131b,
    roughness: 0.08,
    metalness: 0.25
  });

  // Draped lower felt cloak
  const skirtGeo = new THREE.ConeGeometry(0.46, 0.72, 24);
  const skirt = new THREE.Mesh(skirtGeo, mat);
  skirt.position.y = 0.36;
  skirt.castShadow = true;
  skirt.receiveShadow = true;
  root.add(skirt);

  // Folded wrap collar
  const scarfGeo = new THREE.TorusGeometry(0.32, 0.11, 14, 28);
  scarfGeo.rotateX(Math.PI * 0.44);
  scarfGeo.rotateZ(0.18);
  const scarf = new THREE.Mesh(scarfGeo, mat);
  scarf.position.y = 0.56;
  scarf.castShadow = true;
  root.add(scarf);

  // Tilted hood head
  const hoodGeo = new THREE.TorusGeometry(0.28, 0.14, 14, 28);
  const hood = new THREE.Mesh(hoodGeo, mat);
  hood.position.set(0.02, 0.92, 0.02);
  hood.rotation.y = 0.25;
  hood.rotation.x = -0.18;
  hood.castShadow = true;
  root.add(hood);

  // Recessed dark visor core
  const visorGeo = new THREE.SphereGeometry(0.24, 18, 18);
  const visor = new THREE.Mesh(visorGeo, darkMat);
  visor.position.set(0.03, 0.91, 0.08);
  root.add(visor);

  // Optical lens bezel + glass lens + catchlight
  const bezelGeo = new THREE.TorusGeometry(0.11, 0.024, 10, 24);
  const bezel = new THREE.Mesh(bezelGeo, chromeMat);
  bezel.position.set(0.06, 0.92, 0.29);
  root.add(bezel);

  const glassGeo = new THREE.SphereGeometry(0.095, 16, 16);
  glassGeo.scale(1, 1, 0.5);
  const glass = new THREE.Mesh(glassGeo, lensMat);
  glass.position.set(0.06, 0.92, 0.27);
  root.add(glass);

  const glintGeo = new THREE.SphereGeometry(0.028, 10, 10);
  const glintMat = new THREE.MeshBasicMaterial({ color: 0xffffff });
  const glint = new THREE.Mesh(glintGeo, glintMat);
  glint.position.set(0.025, 0.955, 0.32);
  root.add(glint);

  return root;
}

function buildMascotById(id, renderer) {
  if (id === 'sky') return buildSkyMascot(renderer);
  if (id === 'ocean') return buildOceanMascot(renderer);
  if (id === 'power') return buildPowerMascot(renderer);
  if (id === 'nature') return buildNatureMascot(renderer);
  return buildHomeMascot(renderer);
}

function buildMossyBranch(renderer, span = 5.8) {
  const group = new THREE.Group();
  const barkTex = makeBarkTexture(renderer);
  const barkMat = new THREE.MeshStandardMaterial({
    map: barkTex,
    roughness: 0.92,
    metalness: 0.0
  });
  const mossMat = new THREE.MeshStandardMaterial({
    color: 0x6ea83b,
    roughness: 0.88,
    metalness: 0.0
  });
  const blossomMat = new THREE.MeshStandardMaterial({
    color: 0xffd9cf,
    roughness: 0.6,
    metalness: 0.0
  });
  const coreMat = new THREE.MeshStandardMaterial({
    color: 0xe6a145,
    roughness: 0.5
  });

  const curve = new THREE.CatmullRomCurve3([
    new THREE.Vector3(-span * 0.54, -0.22, -0.05),
    new THREE.Vector3(-span * 0.22, -0.14, 0.05),
    new THREE.Vector3(0.0, -0.12, 0.0),
    new THREE.Vector3(span * 0.25, -0.15, 0.06),
    new THREE.Vector3(span * 0.54, -0.06, -0.04)
  ]);
  const branchGeo = new THREE.TubeGeometry(curve, 36, 0.16, 12, false);
  const branch = new THREE.Mesh(branchGeo, barkMat);
  branch.receiveShadow = true;
  branch.castShadow = true;
  group.add(branch);

  // Instanced moss clusters along top of branch
  const mossGeo = new THREE.IcosahedronGeometry(0.11, 1);
  const mossCount = 46;
  const mossMesh = new THREE.InstancedMesh(mossGeo, mossMat, mossCount);
  const dummy = new THREE.Object3D();
  for (let i = 0; i < mossCount; i++) {
    const u = i / (mossCount - 1);
    const pt = curve.getPoint(u);
    const jitterZ = Math.sin(i * 4.3) * 0.14;
    const jitterY = Math.cos(i * 2.7) * 0.03;
    dummy.position.set(pt.x, pt.y + 0.11 + jitterY, pt.z + jitterZ);
    const s = 0.72 + (Math.sin(i * 7.1) * 0.5 + 0.5) * 0.75;
    dummy.scale.set(s * 1.35, s * 0.55, s);
    dummy.rotation.set(0, i * 0.9, 0);
    dummy.updateMatrix();
    mossMesh.setMatrixAt(i, dummy.matrix);
  }
  mossMesh.receiveShadow = true;
  group.add(mossMesh);

  // Small botanical flowers
  const flowerCount = 8;
  const flowerGeo = new THREE.DodecahedronGeometry(0.065, 0);
  const flowerMesh = new THREE.InstancedMesh(flowerGeo, blossomMat, flowerCount);
  const coreMesh = new THREE.InstancedMesh(new THREE.SphereGeometry(0.028, 8, 8), coreMat, flowerCount);
  for (let i = 0; i < flowerCount; i++) {
    const u = 0.08 + (i / (flowerCount - 1)) * 0.84;
    const pt = curve.getPoint(u);
    const zOff = (i % 2 === 0 ? 1 : -1) * 0.17;
    dummy.position.set(pt.x, pt.y + 0.13, pt.z + zOff);
    dummy.scale.set(1, 0.55, 1);
    dummy.rotation.set(0.2, i * 1.1, 0);
    dummy.updateMatrix();
    flowerMesh.setMatrixAt(i, dummy.matrix);
    dummy.position.y += 0.02;
    dummy.scale.set(1, 1, 1);
    dummy.updateMatrix();
    coreMesh.setMatrixAt(i, dummy.matrix);
  }
  group.add(flowerMesh);
  group.add(coreMesh);

  return { group, curve };
}

function addThreePointLights(scene, renderer, includeGroundShadow) {
  const pmrem = new THREE.PMREMGenerator(renderer);
  const envTex = pmrem.fromScene(new RoomEnvironment(), 0.04).texture;
  scene.environment = envTex;
  scene.environmentIntensity = 0.62;
  pmrem.dispose();

  const hemi = new THREE.HemisphereLight(0xf8fbff, 0x6b784c, 0.82);
  scene.add(hemi);

  const key = new THREE.DirectionalLight(0xfff5e4, 1.9);
  key.position.set(3.5, 6.2, 5.0);
  if (includeGroundShadow) {
    key.castShadow = true;
    key.shadow.mapSize.set(1024, 1024);
    key.shadow.camera.near = 1;
    key.shadow.camera.far = 16;
    key.shadow.camera.left = -4;
    key.shadow.camera.right = 4;
    key.shadow.camera.top = 3;
    key.shadow.camera.bottom = -2;
    key.shadow.bias = -0.0008;
  }
  scene.add(key);

  const rim = new THREE.DirectionalLight(0xffe7d1, 0.65);
  rim.position.set(-4.2, 3.0, -3.5);
  scene.add(rim);
}

/* 1. HERO 5-CHARACTER INTERACTIVE BRANCH DIORAMA */
let heroInstance = null;

function mountHero(container) {
  if (!container) return null;
  if (heroInstance && heroInstance.container === container) {
    heroInstance.scheduler.start();
    return heroInstance;
  }
  container.innerHTML = '';
  const w = Math.max(container.clientWidth || 720, 320);
  const h = Math.max(container.clientHeight || 275, 220);

  let created;
  try {
    created = makeRenderer(container, w, h);
  } catch {
    return null;
  }
  const { renderer, gl, isSoft } = created;
  const scene = new THREE.Scene();
  addThreePointLights(scene, renderer, !isSoft);

  const camera = new THREE.PerspectiveCamera(32, w / h, 0.1, 40);
  camera.position.set(0, 1.05, 6.6);
  camera.lookAt(0, 0.42, 0);

  const { group: branchGroup, curve } = buildMossyBranch(renderer, 5.7);
  branchGroup.position.y = -0.05;
  scene.add(branchGroup);

  const shadowTex = makeContactShadowTexture();
  const shadowGeo = new THREE.PlaneGeometry(0.95, 0.55);
  const shadowMat = new THREE.MeshBasicMaterial({ map: shadowTex, transparent: true, depthWrite: false });

  const specs = [
    { id: 'sky', u: 0.12, scale: 0.94, phase: 0.0 },
    { id: 'ocean', u: 0.31, scale: 0.92, phase: 1.2 },
    { id: 'power', u: 0.50, scale: 0.98, phase: 2.3 },
    { id: 'nature', u: 0.69, scale: 0.88, phase: 3.5 },
    { id: 'home', u: 0.88, scale: 0.92, phase: 4.7 }
  ];

  const mascots = [];
  specs.forEach(sp => {
    const pt = curve.getPoint(sp.u);
    const holder = new THREE.Group();
    holder.position.set(pt.x, pt.y + 0.02, pt.z);
    const mesh = buildMascotById(sp.id, renderer);
    mesh.scale.setScalar(sp.scale);
    holder.add(mesh);

    const sh = new THREE.Mesh(shadowGeo, shadowMat);
    sh.rotation.x = -Math.PI * 0.5;
    sh.position.set(0, 0.015, 0);
    holder.add(sh);

    scene.add(holder);
    mascots.push({
      id: sp.id,
      holder,
      mesh,
      shadow: sh,
      baseY: pt.y + 0.02,
      phase: sp.phase,
      jumpVel: 0,
      jumpY: 0,
      spinVel: 0,
      spinY: 0
    });
  });

  // Floating sunlit sparkles / petals (InstancedMesh)
  const sparkCount = 18;
  const sparkGeo = new THREE.OctahedronGeometry(0.036, 0);
  const sparkMat = new THREE.MeshStandardMaterial({
    color: 0xf7cf63,
    emissive: 0xd99b26,
    emissiveIntensity: 0.45,
    roughness: 0.3
  });
  const sparkles = new THREE.InstancedMesh(sparkGeo, sparkMat, sparkCount);
  const sparkData = Array.from({ length: sparkCount }, (_, i) => ({
    x: -2.8 + (i / (sparkCount - 1)) * 5.6,
    y: 0.3 + (i % 5) * 0.32,
    z: -0.4 + ((i * 7) % 10) * 0.08,
    speed: 0.25 + (i % 4) * 0.09,
    phase: i * 1.1
  }));
  scene.add(sparkles);
  const dummy = new THREE.Object3D();

  // Pointer parallax & click-to-bounce raycasting
  const pointer = new THREE.Vector2(0, 0);
  const smoothPointer = new THREE.Vector2(0, 0);
  const raycaster = new THREE.Raycaster();

  const onPointerMove = e => {
    const rect = renderer.domElement.getBoundingClientRect();
    if (!rect.width || !rect.height) return;
    pointer.x = ((e.clientX - rect.left) / rect.width) * 2 - 1;
    pointer.y = -((e.clientY - rect.top) / rect.height) * 2 + 1;
  };
  const onPointerDown = e => {
    onPointerMove(e);
    raycaster.setFromCamera(pointer, camera);
    const hits = raycaster.intersectObjects(mascots.map(m => m.mesh), true);
    if (hits.length > 0) {
      let obj = hits[0].object;
      while (obj && !obj.userData.missionId) obj = obj.parent;
      const target = obj && mascots.find(m => m.id === obj.userData.missionId);
      if (target) {
        target.jumpVel = 3.2;
        target.spinVel = 9.0;
        if (typeof window.kkPlayBounceTone === 'function') window.kkPlayBounceTone(target.id);
        return;
      }
    }
    // Otherwise ripple bounce across all 5 mascots!
    mascots.forEach((m, idx) => {
      window.setTimeout(() => {
        m.jumpVel = 2.6;
        m.spinVel = 6.2;
      }, idx * 75);
    });
  };
  renderer.domElement.addEventListener('pointermove', onPointerMove, { passive: true });
  renderer.domElement.addEventListener('pointerdown', onPointerDown);

  let prevT = 0;
  const scheduler = createScheduler(gl, isSoft, t => {
    const dt = Math.min(0.05, Math.max(0.001, t - prevT));
    prevT = t;
    smoothPointer.lerp(pointer, 0.08);

    // Subtle camera breathing sway
    camera.position.x = smoothPointer.x * 0.22;
    camera.position.y = 1.05 + smoothPointer.y * 0.1;
    camera.lookAt(0, 0.42, 0);

    mascots.forEach(m => {
      // Hop physics
      if (m.jumpY > 0 || m.jumpVel > 0) {
        m.jumpY += m.jumpVel * dt;
        m.jumpVel -= 11.5 * dt;
        if (m.jumpY <= 0) {
          m.jumpY = 0;
          m.jumpVel = 0;
        }
      }
      if (m.spinVel > 0.05) {
        m.spinY += m.spinVel * dt;
        m.spinVel *= 0.92;
      } else {
        m.spinVel = 0;
        m.spinY *= 0.88;
      }

      const idleBob = Math.sin(t * 2.1 + m.phase) * 0.035;
      const breathe = 1 + Math.sin(t * 2.1 + m.phase) * 0.025;
      m.holder.position.y = m.baseY + Math.max(0, idleBob) + m.jumpY;
      m.mesh.scale.set(
        specs.find(s => s.id === m.id).scale * (1 / Math.sqrt(breathe)),
        specs.find(s => s.id === m.id).scale * breathe,
        specs.find(s => s.id === m.id).scale * (1 / Math.sqrt(breathe))
      );
      m.mesh.rotation.y = smoothPointer.x * 0.28 + m.spinY;
      m.mesh.rotation.z = Math.sin(t * 1.45 + m.phase) * 0.045;
      const shadowFade = Math.max(0.35, 1 - m.jumpY * 0.9);
      m.shadow.scale.setScalar(shadowFade);
    });

    sparkData.forEach((sp, idx) => {
      const yCycle = ((sp.y + t * sp.speed) % 1.85) + 0.1;
      dummy.position.set(
        sp.x + Math.sin(t * 1.1 + sp.phase) * 0.14,
        yCycle,
        sp.z + Math.cos(t * 0.9 + sp.phase) * 0.1
      );
      dummy.rotation.set(t * 1.5 + idx, t * 2.1, 0);
      const pulse = 0.65 + 0.45 * Math.sin(t * 3.0 + sp.phase);
      dummy.scale.setScalar(pulse);
      dummy.updateMatrix();
      sparkles.setMatrixAt(idx, dummy.matrix);
    });
    sparkles.instanceMatrix.needsUpdate = true;

    renderer.render(scene, camera);
  });

  const resize = () => {
    const nw = container.clientWidth || 720;
    const nh = container.clientHeight || 275;
    if (nw > 10 && nh > 10) {
      camera.aspect = nw / nh;
      camera.updateProjectionMatrix();
      renderer.setSize(nw, nh, false);
    }
  };
  const ro = typeof ResizeObserver !== 'undefined' ? new ResizeObserver(resize) : null;
  if (ro) ro.observe(container);

  scheduler.renderOnce();
  scheduler.start();

  heroInstance = {
    container,
    scheduler,
    wave() {
      mascots.forEach((m, idx) => {
        window.setTimeout(() => {
          m.jumpVel = 3.0;
          m.spinVel = 7.5;
        }, idx * 80);
      });
    }
  };
  return heroInstance;
}

/* 2. PERSISTENT SINGLE-MASCOT RENDERER FOR ACTIVE MISSION HEADER */
let missionRendererState = null;

function ensureMissionRendererState() {
  if (missionRendererState) return missionRendererState;
  const host = document.createElement('div');
  host.style.width = '100%';
  host.style.height = '100%';
  let created;
  try {
    created = makeRenderer(host, 96, 96);
  } catch {
    return null;
  }
  const { renderer, gl, isSoft } = created;
  const scene = new THREE.Scene();
  addThreePointLights(scene, renderer, false);

  const camera = new THREE.PerspectiveCamera(34, 1, 0.1, 20);
  camera.position.set(0, 0.85, 2.55);
  camera.lookAt(0, 0.45, 0);

  // Mossy turf disc pedestal
  const discGeo = new THREE.CylinderGeometry(0.62, 0.66, 0.1, 24);
  const discMat = new THREE.MeshStandardMaterial({ color: 0x6ea83b, roughness: 0.88 });
  const disc = new THREE.Mesh(discGeo, discMat);
  disc.position.y = -0.05;
  scene.add(disc);

  const shadowMat = new THREE.MeshBasicMaterial({
    map: makeContactShadowTexture(),
    transparent: true,
    depthWrite: false
  });
  const shadow = new THREE.Mesh(new THREE.PlaneGeometry(0.95, 0.95), shadowMat);
  shadow.rotation.x = -Math.PI * 0.5;
  shadow.position.y = 0.005;
  scene.add(shadow);

  const mascotMap = {};
  ['sky', 'ocean', 'power', 'nature', 'home'].forEach(id => {
    const g = buildMascotById(id, renderer);
    g.visible = false;
    scene.add(g);
    mascotMap[id] = g;
  });

  // Mini celebratory 3D sparkles around mascot
  const miniCount = 8;
  const miniGeo = new THREE.OctahedronGeometry(0.042, 0);
  const miniMat = new THREE.MeshStandardMaterial({
    color: 0xf7cf63,
    emissive: 0xe6a119,
    emissiveIntensity: 0.65,
    roughness: 0.25
  });
  const miniStars = new THREE.InstancedMesh(miniGeo, miniMat, miniCount);
  miniStars.visible = false;
  scene.add(miniStars);
  const miniDummy = new THREE.Object3D();

  const state = {
    canvas: renderer.domElement,
    renderer,
    scene,
    camera,
    shadow,
    mascotMap,
    miniStars,
    activeId: 'sky',
    paused: false,
    idlePhase: 0,
    hoverWeight: 0,
    mascotWeight: 0,
    headTiltCur: 0,
    bounceVel: 0,
    bounceY: 0,
    spinY: 0,
    spinVel: 0,
    wiggleAmp: 0,
    cardHovered: false,
    mascotHovered: false,
    joyTimer: 0,
    scheduler: null
  };

  function applyRestingPose(m) {
    if (!m) return;
    m.position.set(0, 0, 0);
    m.scale.set(1, 1, 1);
    m.rotation.set(0, 0, 0);
    state.shadow.scale.setScalar(1);
    state.miniStars.visible = false;
  }

  let prevT = 0;
  state.scheduler = createScheduler(gl, isSoft, t => {
    const dt = Math.min(0.05, Math.max(0.001, t - prevT));
    prevT = t;
    const m = state.mascotMap[state.activeId];
    if (m) {
      if (state.paused) {
        applyRestingPose(m);
        renderer.render(scene, camera);
        return;
      }

      // Advance continuous idle clock only while active (freezes seamlessly when paused)
      state.idlePhase += dt;
      const ip = state.idlePhase;

      // Smoothly damp hover weights so wobble feels organic and responsive
      const targetCard = (state.cardHovered || state.mascotHovered) ? 1 : 0;
      const targetMascot = state.mascotHovered ? 1 : 0;
      state.hoverWeight = THREE.MathUtils.damp(state.hoverWeight, targetCard, targetCard ? 12 : 7, dt);
      state.mascotWeight = THREE.MathUtils.damp(state.mascotWeight, targetMascot, targetMascot ? 14 : 7, dt);

      // Decay burst wiggle & spin smoothly
      state.wiggleAmp = THREE.MathUtils.damp(state.wiggleAmp, 0, 4.2, dt);
      if (state.wiggleAmp < 0.004) state.wiggleAmp = 0;

      if (state.spinVel > 0.05) {
        state.spinY += state.spinVel * dt;
        state.spinVel *= Math.pow(0.18, dt);
      } else {
        state.spinVel = 0;
        state.spinY = THREE.MathUtils.damp(state.spinY, 0, 5.5, dt);
      }

      // 1. Subtle breathing & soft float
      const idleBreathe = 1 + Math.sin(ip * 2.2) * 0.036;
      const idleFloat = Math.max(0, Math.sin(ip * 2.2) * 0.032);

      // 2. Periodic inquisitive head tilting (pauses gracefully on left/right tilt every ~4.4s)
      const tiltPeriod = 4.4;
      const tiltCycle = ip % tiltPeriod;
      const tiltDir = Math.floor(ip / tiltPeriod) % 2 === 0 ? 1 : -1;
      const periodicTiltTarget = tiltCycle < 1.75
        ? Math.sin((tiltCycle / 1.75) * Math.PI) * 0.16 * tiltDir
        : 0;
      state.headTiltCur = THREE.MathUtils.damp(state.headTiltCur, periodicTiltTarget, 6.5, dt);
      const idleSwayZ = Math.sin(ip * 1.35) * 0.045;
      const idleLookY = Math.sin(ip * 0.85) * 0.24;
      const idleNodX = Math.sin(ip * 1.75) * 0.04;

      // 3. Responsive mouse-hover side-to-side wobble & wiggle
      const hoverSwayZ = Math.sin(ip * 11.5) * (0.11 * state.hoverWeight + 0.14 * state.mascotWeight);
      const hoverSwayX = Math.sin(ip * 11.5) * 0.045 * state.mascotWeight;
      const hoverHop = Math.abs(Math.sin(ip * 5.75)) * (0.025 * state.hoverWeight + 0.035 * state.mascotWeight);
      const burstWiggle = Math.sin(ip * 24) * 0.22 * state.wiggleAmp;

      // 4. Click joy jump sequence
      let joyY = 0;
      let joyScaleY = 1;
      let joyScaleXZ = 1;
      let joyWiggleZ = 0;
      if (state.joyTimer > 0) {
        state.joyTimer = Math.max(0, state.joyTimer - dt);
        const p = 1 - state.joyTimer / 0.88;
        if (p < 0.14) {
          const sp = p / 0.14;
          joyScaleY = 1 - 0.16 * Math.sin(sp * Math.PI);
          joyScaleXZ = 1 + 0.1 * Math.sin(sp * Math.PI);
          joyY = -0.02 * Math.sin(sp * Math.PI);
        } else {
          const jp = (p - 0.14) / 0.86;
          const hopWave = Math.abs(Math.sin(jp * Math.PI * 2));
          const damp = 1 - jp * 0.35;
          joyY = hopWave * 0.34 * damp;
          joyScaleY = 1 + hopWave * 0.14 * damp;
          joyScaleXZ = 1 - hopWave * 0.06 * damp + 0.04 * damp;
          joyWiggleZ = Math.sin(jp * Math.PI * 6) * 0.18 * damp;
        }
      }

      const hoverPop = 1 + state.hoverWeight * 0.03 + state.mascotWeight * 0.04;
      const totalScaleY = idleBreathe * joyScaleY * hoverPop;
      const totalScaleXZ = (1 / Math.sqrt(idleBreathe)) * joyScaleXZ * hoverPop;

      m.position.set(hoverSwayX, idleFloat + hoverHop + joyY, 0);
      m.scale.set(totalScaleXZ, totalScaleY, totalScaleXZ);
      m.rotation.y = idleLookY + state.spinY;
      m.rotation.z = state.headTiltCur + idleSwayZ + hoverSwayZ + burstWiggle + joyWiggleZ;
      m.rotation.x = idleNodX + state.hoverWeight * 0.05;

      const shadowScale = Math.max(0.45, 1 - joyY * 1.1);
      state.shadow.scale.setScalar(shadowScale);

      // Update mini celebration sparkles when joy or direct hover wiggle is active
      const showStars = state.joyTimer > 0 || state.wiggleAmp > 0.18 || state.mascotWeight > 0.45;
      state.miniStars.visible = showStars;
      if (showStars) {
        const energy = state.joyTimer > 0
          ? Math.sin((1 - state.joyTimer / 0.88) * Math.PI)
          : Math.max(state.wiggleAmp, state.mascotWeight * 0.65);
        for (let i = 0; i < miniCount; i++) {
          const ang = (i / miniCount) * Math.PI * 2 + ip * 3.4;
          const rad = 0.56 + 0.18 * energy;
          const sy = 0.35 + ((i % 4) * 0.22) + energy * 0.28;
          miniDummy.position.set(Math.cos(ang) * rad, sy, Math.sin(ang) * rad * 0.65);
          miniDummy.rotation.set(ip * 3 + i, ip * 4, i);
          miniDummy.scale.setScalar(Math.max(0.01, energy * 1.15));
          miniDummy.updateMatrix();
          state.miniStars.setMatrixAt(i, miniDummy.matrix);
        }
        state.miniStars.instanceMatrix.needsUpdate = true;
      }
    }
    renderer.render(scene, camera);
  });

  state.applyRestingPose = applyRestingPose;
  missionRendererState = state;
  return state;
}

function setMissionPaused(paused) {
  const st = missionRendererState;
  if (!st) return;
  const next = Boolean(paused);
  st.paused = next;
  const m = st.mascotMap[st.activeId];
  if (next) {
    st.cardHovered = false;
    st.mascotHovered = false;
    st.hoverWeight = 0;
    st.mascotWeight = 0;
    st.wiggleAmp = 0;
    st.joyTimer = 0;
    st.spinVel = 0;
    st.spinY = 0;
    if (st.applyRestingPose) st.applyRestingPose(m);
    st.renderer.render(st.scene, st.camera);
    st.scheduler.stop();
  } else {
    st.scheduler.start();
  }
}

function mountMissionMascot(container, missionId, opts) {
  if (!container) return;
  const st = ensureMissionRendererState();
  if (!st) return;
  const id = st.mascotMap[missionId] ? missionId : 'sky';
  Object.keys(st.mascotMap).forEach(k => {
    st.mascotMap[k].visible = k === id;
  });
  st.activeId = id;
  container.innerHTML = '';
  container.appendChild(st.canvas);
  const size = Math.max(container.clientWidth || 68, 56);
  st.renderer.setSize(size, size, false);
  const isComplete = (opts && typeof opts.paused === 'boolean')
    ? opts.paused
    : Boolean(container.closest('.mission-card.is-complete, .mission-card[data-mission-complete="true"]'));
  setMissionPaused(isComplete);
  if (!isComplete) {
    st.scheduler.renderOnce();
    st.scheduler.start();
  }
}

function triggerMissionJoy(missionId) {
  const st = missionRendererState;
  if (!st || st.paused) return;
  if (missionId && st.mascotMap[missionId] && st.activeId !== missionId) {
    Object.keys(st.mascotMap).forEach(k => {
      st.mascotMap[k].visible = k === missionId;
    });
    st.activeId = missionId;
  }
  st.joyTimer = 0.88;
  st.spinVel = 10.5;
  st.wiggleAmp = 0.7;
  if (REDUCED_MOTION) st.scheduler.renderOnce();
}

function triggerMissionWiggle() {
  const st = missionRendererState;
  if (!st || st.paused) return;
  st.wiggleAmp = Math.max(st.wiggleAmp, 0.95);
  if (REDUCED_MOTION) st.scheduler.renderOnce();
}

function setMissionCardHover(hovered) {
  const st = missionRendererState;
  if (!st || st.paused) return;
  st.cardHovered = Boolean(hovered);
}

function setMissionMascotHover(hovered) {
  const st = missionRendererState;
  if (!st || st.paused) return;
  st.mascotHovered = Boolean(hovered);
  if (hovered) st.wiggleAmp = Math.max(st.wiggleAmp, 0.72);
}

/* 3. PERSISTENT CELEBRATION MODAL 3D STAGE */
let modalRendererState = null;

function ensureModalRendererState(container) {
  if (modalRendererState) return modalRendererState;
  const w = Math.max(container.clientWidth || 520, 280);
  const h = Math.max(container.clientHeight || 156, 130);
  let created;
  try {
    created = makeRenderer(container, w, h);
  } catch {
    return null;
  }
  const { renderer, gl, isSoft } = created;
  const scene = new THREE.Scene();
  addThreePointLights(scene, renderer, !isSoft);

  const camera = new THREE.PerspectiveCamera(30, w / h, 0.1, 30);
  camera.position.set(0, 1.0, 6.2);
  camera.lookAt(0, 0.45, 0);

  const { group: branch, curve } = buildMossyBranch(renderer, 5.4);
  branch.position.y = -0.04;
  scene.add(branch);

  const mascotSpecs = [
    { id: 'sky', u: 0.12, phase: 0.0 },
    { id: 'ocean', u: 0.31, phase: 0.9 },
    { id: 'power', u: 0.50, phase: 1.8 },
    { id: 'nature', u: 0.69, phase: 2.7 },
    { id: 'home', u: 0.88, phase: 3.6 }
  ];
  const shadowMat = new THREE.MeshBasicMaterial({ map: makeContactShadowTexture(), transparent: true, depthWrite: false });
  const shadowGeo = new THREE.PlaneGeometry(0.9, 0.5);

  const actors = mascotSpecs.map(sp => {
    const pt = curve.getPoint(sp.u);
    const holder = new THREE.Group();
    holder.position.set(pt.x, pt.y + 0.02, pt.z);
    const mesh = buildMascotById(sp.id, renderer);
    mesh.scale.setScalar(0.92);
    holder.add(mesh);
    const sh = new THREE.Mesh(shadowGeo, shadowMat);
    sh.rotation.x = -Math.PI * 0.5;
    sh.position.y = 0.015;
    holder.add(sh);
    scene.add(holder);
    return { id: sp.id, holder, mesh, baseY: pt.y + 0.02, phase: sp.phase };
  });

  // Celebration golden stars
  const starCount = 24;
  const starGeo = new THREE.OctahedronGeometry(0.055, 0);
  const starMat = new THREE.MeshStandardMaterial({
    color: 0xf7cf63,
    emissive: 0xe6a119,
    emissiveIntensity: 0.55,
    roughness: 0.25
  });
  const stars = new THREE.InstancedMesh(starGeo, starMat, starCount);
  scene.add(stars);
  const dummy = new THREE.Object3D();

  const state = {
    container,
    renderer,
    camera,
    actors,
    featuredId: 'sky',
    celebrateStart: performance.now() * 0.001,
    scheduler: createScheduler(gl, isSoft, t => {
      actors.forEach(a => {
        const isFeatured = a.id === state.featuredId;
        const hop = Math.abs(Math.sin(t * (isFeatured ? 4.8 : 3.4) + a.phase)) * (isFeatured ? 0.26 : 0.11);
        a.holder.position.y = a.baseY + hop;
        a.mesh.rotation.y = isFeatured ? Math.sin(t * 2.5) * 0.55 : Math.sin(t * 1.4 + a.phase) * 0.22;
        a.mesh.rotation.z = Math.sin(t * 3.0 + a.phase) * 0.08;
      });
      for (let i = 0; i < starCount; i++) {
        const x = -2.6 + (i / (starCount - 1)) * 5.2;
        const y = ((0.2 + i * 0.17 + t * 0.55) % 1.9) + 0.1;
        dummy.position.set(x + Math.sin(t * 2 + i) * 0.12, y, Math.cos(i * 1.7) * 0.35);
        dummy.rotation.set(t * 2 + i, t * 2.6, i);
        const s = 0.65 + 0.45 * Math.sin(t * 4 + i);
        dummy.scale.setScalar(s);
        dummy.updateMatrix();
        stars.setMatrixAt(i, dummy.matrix);
      }
      stars.instanceMatrix.needsUpdate = true;
      renderer.render(scene, camera);
    })
  };

  modalRendererState = state;
  return state;
}

function mountCelebration(container, missionId) {
  if (!container) return;
  const st = ensureModalRendererState(container);
  if (!st) return;
  st.featuredId = missionId || 'sky';
  const w = Math.max(container.clientWidth || 520, 280);
  const h = Math.max(container.clientHeight || 156, 130);
  st.camera.aspect = w / h;
  st.camera.updateProjectionMatrix();
  st.renderer.setSize(w, h, false);
  st.scheduler.renderOnce();
  st.scheduler.start();
}

function pauseCelebration() {
  if (modalRendererState) modalRendererState.scheduler.stop();
}

function pauseHero() {
  if (heroInstance) heroInstance.scheduler.stop();
}

function pauseMissionMascot() {
  if (missionRendererState) {
    missionRendererState.cardHovered = false;
    missionRendererState.mascotHovered = false;
    missionRendererState.scheduler.stop();
  }
}

window.KK3D = {
  mountHero,
  pauseHero,
  mountMissionMascot,
  pauseMissionMascot,
  setMissionPaused,
  triggerMissionJoy,
  triggerMissionWiggle,
  setMissionCardHover,
  setMissionMascotHover,
  mountCelebration,
  pauseCelebration,
  waveHero() {
    if (heroInstance) heroInstance.wave();
  }
};

function autoBootHero() {
  const heroStage = document.getElementById('kk-hero-3d');
  if (heroStage && document.body.classList.contains('kk-landing-mode')) {
    const inst = mountHero(heroStage);
    if (inst) {
      const fallback = document.getElementById('kk-hero-svg-fallback');
      if (fallback) fallback.style.display = 'none';
    }
  }
  const activeOrb = document.querySelector('.mission-orb-3d[data-kk-mascot]');
  if (activeOrb && !document.body.classList.contains('kk-landing-mode')) {
    mountMissionMascot(activeOrb, activeOrb.dataset.kkMascot || 'sky');
  }
}

if (document.readyState === 'loading') {
  document.addEventListener('DOMContentLoaded', autoBootHero);
} else {
  autoBootHero();
}
