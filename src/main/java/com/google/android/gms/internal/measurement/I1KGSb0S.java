package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class I1KGSb0S implements Comparator {
    public final /* synthetic */ SFMiYa njNibPNp;
    public final /* synthetic */ ZSCv5 vo5p9AUA;

    public I1KGSb0S(SFMiYa sFMiYa, ZSCv5 zSCv5) {
        this.njNibPNp = sFMiYa;
        this.vo5p9AUA = zSCv5;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        O5Z56VT6 o5z56vt6 = (O5Z56VT6) obj;
        O5Z56VT6 o5z56vt7 = (O5Z56VT6) obj2;
        SFMiYa sFMiYa = this.njNibPNp;
        ZSCv5 zSCv5 = this.vo5p9AUA;
        if (o5z56vt6 instanceof RkdvoZ) {
            return !(o5z56vt7 instanceof RkdvoZ) ? 1 : 0;
        }
        if (o5z56vt7 instanceof RkdvoZ) {
            return -1;
        }
        return sFMiYa == null ? o5z56vt6.zDWsfFRp().compareTo(o5z56vt7.zDWsfFRp()) : (int) NkLCk.eszJ2B0a(sFMiYa.osx7Pl0E(zSCv5, Arrays.asList(o5z56vt6, o5z56vt7)).eLbhX59K().doubleValue());
    }
}
