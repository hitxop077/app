package com.airbnb.lottie;

import android.os.Build;
import java.util.HashSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class O0DWnU {
    public final HashSet eszJ2B0a = new HashSet();

    public boolean aXYSYCVY(UvR31Td uvR31Td) {
        return this.eszJ2B0a.contains(uvR31Td);
    }

    public boolean eszJ2B0a(UvR31Td uvR31Td, boolean z10) {
        if (!z10) {
            return this.eszJ2B0a.remove(uvR31Td);
        }
        if (Build.VERSION.SDK_INT >= uvR31Td.minRequiredSdkVersion) {
            return this.eszJ2B0a.add(uvR31Td);
        }
        j05nfv3.XbU7b.eLbhX59K(String.format("%s is not supported pre SDK %d", uvR31Td.name(), Integer.valueOf(uvR31Td.minRequiredSdkVersion)));
        return false;
    }
}
