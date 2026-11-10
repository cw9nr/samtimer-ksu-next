#!/system/bin/sh
exec >/data/local/tmp/w/umh-kdp.log 2>&1
echo "start uid=$(id -u) ctx=$(cat /proc/self/attr/current 2>/dev/null) enforce=$(getenforce 2>/dev/null)"
MGR="com.rifsxd.ksunext"
if pm path me.weishu.kernelsu >/dev/null 2>&1 && ! pm path com.rifsxd.ksunext >/dev/null 2>&1; then
  MGR="me.weishu.kernelsu"
fi
export MGR
echo "target manager=$MGR"
unshare -m sh -c '
  mount --bind /data/local/tmp/ksud-s25u-kdp /system/bin/logcat || { echo mount_failed; exit 11; }
  echo "bind mounted kdp"
  /system/bin/logcat --version
  /system/bin/logcat late-load --allow-shell --package-name "${MGR:-com.rifsxd.ksunext}"
  echo "late_rc=$?"
'
echo "outer_rc=$?"
grep -i kernelsu /proc/modules 2>/dev/null || echo no-module
ls -l /data/adb/ksud /data/adb/ksu/bin/ksud 2>&1 | head
