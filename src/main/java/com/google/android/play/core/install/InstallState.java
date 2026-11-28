package com.google.android.play.core.install;

import a9xhjro.O5Z56VT6;
import android.content.Intent;
import ib355ar.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class InstallState {
    public static InstallState osx7Pl0E(Intent intent, O5Z56VT6 o5z56vt6) {
        o5z56vt6.eszJ2B0a("List of extras in received intent needed by fromUpdateIntent:", new Object[0]);
        o5z56vt6.eszJ2B0a("Key: %s; value: %s", "install.status", Integer.valueOf(intent.getIntExtra("install.status", 0)));
        o5z56vt6.eszJ2B0a("Key: %s; value: %s", "error.code", Integer.valueOf(intent.getIntExtra("error.code", 0)));
        return new RFQ3AA8(intent.getIntExtra("install.status", 0), intent.getLongExtra("bytes.downloaded", 0L), intent.getLongExtra("total.bytes.to.download", 0L), intent.getIntExtra("error.code", 0), intent.getStringExtra("package.name"));
    }

    public abstract int aXYSYCVY();

    public abstract int eLbhX59K();

    public abstract long eszJ2B0a();

    public abstract long ivfTYNl();

    public abstract String zDWsfFRp();
}
