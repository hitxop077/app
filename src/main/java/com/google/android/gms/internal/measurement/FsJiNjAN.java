package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class FsJiNjAN extends IMpOqqn {
    @Override // com.google.android.gms.internal.measurement.IMpOqqn
    public final O5Z56VT6 aXYSYCVY(String str, ZSCv5 zSCv5, List list) {
        if (str == null || str.isEmpty() || !zSCv5.dUI84(str)) {
            throw new IllegalArgumentException(String.format("Command not found: %s", str));
        }
        O5Z56VT6 o5z56vt6ELbhX59K = zSCv5.eLbhX59K(str);
        if (o5z56vt6ELbhX59K instanceof SFMiYa) {
            return ((SFMiYa) o5z56vt6ELbhX59K).osx7Pl0E(zSCv5, list);
        }
        throw new IllegalArgumentException(String.format("Function %s is not defined", str));
    }
}
