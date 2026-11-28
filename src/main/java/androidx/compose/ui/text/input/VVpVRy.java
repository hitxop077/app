package androidx.compose.ui.text.input;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VVpVRy {
    public static final long eszJ2B0a(long j10, long j11) {
        int iZPJpxWz;
        int iQ1ORKN = androidx.compose.ui.text.Kuh1mAB7.q1ORKN(j10);
        int iQLLw0g = androidx.compose.ui.text.Kuh1mAB7.qLLw0g(j10);
        if (androidx.compose.ui.text.Kuh1mAB7.mTWLV(j11, j10)) {
            if (androidx.compose.ui.text.Kuh1mAB7.zDWsfFRp(j11, j10)) {
                iQ1ORKN = androidx.compose.ui.text.Kuh1mAB7.q1ORKN(j11);
                iQLLw0g = iQ1ORKN;
            } else {
                if (androidx.compose.ui.text.Kuh1mAB7.zDWsfFRp(j10, j11)) {
                    iZPJpxWz = androidx.compose.ui.text.Kuh1mAB7.zPJpxWz(j11);
                } else if (androidx.compose.ui.text.Kuh1mAB7.ivfTYNl(j11, iQ1ORKN)) {
                    iQ1ORKN = androidx.compose.ui.text.Kuh1mAB7.q1ORKN(j11);
                    iZPJpxWz = androidx.compose.ui.text.Kuh1mAB7.zPJpxWz(j11);
                } else {
                    iQLLw0g = androidx.compose.ui.text.Kuh1mAB7.q1ORKN(j11);
                }
                iQLLw0g -= iZPJpxWz;
            }
        } else if (iQLLw0g > androidx.compose.ui.text.Kuh1mAB7.q1ORKN(j11)) {
            iQ1ORKN -= androidx.compose.ui.text.Kuh1mAB7.zPJpxWz(j11);
            iZPJpxWz = androidx.compose.ui.text.Kuh1mAB7.zPJpxWz(j11);
            iQLLw0g -= iZPJpxWz;
        }
        return androidx.compose.ui.text.ECK8f.aXYSYCVY(iQ1ORKN, iQLLw0g);
    }
}
