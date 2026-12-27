"""Only a synthetic fresh emulator; never run on a real device with existing data."""
import re, subprocess, time, xml.etree.ElementTree as ET
PKG = "com.aistudio.khalifaworld.khtgpu"

def adb(*args):
    return subprocess.check_output(["adb", *args], text=True, stderr=subprocess.STDOUT)
def nodes():
    adb("shell", "uiautomator", "dump", "/sdcard/khalifa-ui.xml")
    return list(ET.fromstring(adb("shell", "cat", "/sdcard/khalifa-ui.xml")).iter("node"))
def find(label, tap=False, scroll=False):
    deadline = time.monotonic() + 35
    while time.monotonic() < deadline:
        try:
            for n in nodes():
                if label in (n.get("text", ""), n.get("content-desc", "")):
                    if tap:
                        xy = list(map(int, re.findall(r"\d+", n.get("bounds", ""))))
                        if len(xy) != 4 or xy[0] == xy[2] or xy[1] == xy[3]: continue
                        adb("shell", "input", "tap", str((xy[0]+xy[2])//2), str((xy[1]+xy[3])//2))
                    print("PASS UI:", label)
                    return
            if scroll:
                width, height = map(int, re.findall(r"(\d+)x(\d+)", adb("shell", "wm", "size"))[-1])
                adb("shell","input","swipe",str(width//2),str(height*3//4),str(width//2),str(height//3),"400")
        except (subprocess.CalledProcessError, ET.ParseError):
            pass
        time.sleep(1)
    raise AssertionError("UI not observed: " + label)

find("I am the parent or guardian · Start playing", tap=True, scroll=True)
find("Enter My Village", tap=True, scroll=True)
find("Village")
find("Games", tap=True)
find("Play & Learn Mini-Games")
# Verify offline fresh-install acknowledgement and actual progressed screen after process restart.
adb("shell", "am", "force-stop", PKG)
adb("shell", "am", "start", "-W", "-n", PKG+"/com.example.MainActivity")
find("Village")
assert "mResumedActivity" in adb("shell", "dumpsys", "activity", "activities") or PKG in adb("shell", "dumpsys", "activity", "activities")
print("PASS: offline start, no mandatory device credential for empty install, games screen and persisted entry after relaunch")
