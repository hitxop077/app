package com.google.common.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class H8UuVVi {
    public final boolean aXYSYCVY;
    public final RFQ3AA8 eLbhX59K;
    public final LNd998w eszJ2B0a;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst extends com.google.common.base.AAnYcst {
        public int fdmP9GD = 0;
        public final CharSequence gmzPK;
        public int vskcqLTQ;
        public final boolean xINpNt2d;
        public final LNd998w zYD7SXW6;

        public AAnYcst(H8UuVVi h8UuVVi, CharSequence charSequence) {
            this.zYD7SXW6 = h8UuVVi.eszJ2B0a;
            this.xINpNt2d = h8UuVVi.aXYSYCVY;
            this.vskcqLTQ = h8UuVVi.zDWsfFRp;
            this.gmzPK = charSequence;
        }

        public abstract int ivfTYNl(int i10);

        public abstract int osx7Pl0E(int i10);

        @Override // com.google.common.base.AAnYcst
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public String eszJ2B0a() {
            int i10 = this.fdmP9GD;
            while (true) {
                int i11 = this.fdmP9GD;
                if (i11 == -1) {
                    return (String) aXYSYCVY();
                }
                int iOsx7Pl0E = osx7Pl0E(i11);
                if (iOsx7Pl0E == -1) {
                    iOsx7Pl0E = this.gmzPK.length();
                    this.fdmP9GD = -1;
                } else {
                    this.fdmP9GD = ivfTYNl(iOsx7Pl0E);
                }
                int i12 = this.fdmP9GD;
                if (i12 == i10) {
                    int i13 = i12 + 1;
                    this.fdmP9GD = i13;
                    if (i13 > this.gmzPK.length()) {
                        this.fdmP9GD = -1;
                    }
                } else {
                    while (i10 < iOsx7Pl0E && this.zYD7SXW6.ivfTYNl(this.gmzPK.charAt(i10))) {
                        i10++;
                    }
                    while (iOsx7Pl0E > i10 && this.zYD7SXW6.ivfTYNl(this.gmzPK.charAt(iOsx7Pl0E - 1))) {
                        iOsx7Pl0E--;
                    }
                    if (!this.xINpNt2d || i10 != iOsx7Pl0E) {
                        int i14 = this.vskcqLTQ;
                        if (i14 == 1) {
                            iOsx7Pl0E = this.gmzPK.length();
                            this.fdmP9GD = -1;
                            while (iOsx7Pl0E > i10 && this.zYD7SXW6.ivfTYNl(this.gmzPK.charAt(iOsx7Pl0E - 1))) {
                                iOsx7Pl0E--;
                            }
                        } else {
                            this.vskcqLTQ = i14 - 1;
                        }
                        return this.gmzPK.subSequence(i10, iOsx7Pl0E).toString();
                    }
                    i10 = this.fdmP9GD;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AAnYcst {
        public final /* synthetic */ LNd998w pz7TsV;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(H8UuVVi h8UuVVi, CharSequence charSequence, LNd998w lNd998w) {
            super(h8UuVVi, charSequence);
            this.pz7TsV = lNd998w;
        }

        @Override // com.google.common.base.H8UuVVi.AAnYcst
        public int ivfTYNl(int i10) {
            return i10 + 1;
        }

        @Override // com.google.common.base.H8UuVVi.AAnYcst
        public int osx7Pl0E(int i10) {
            return this.pz7TsV.eLbhX59K(this.gmzPK, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        Iterator eszJ2B0a(H8UuVVi h8UuVVi, CharSequence charSequence);
    }

    public H8UuVVi(RFQ3AA8 rfq3aa8) {
        this(rfq3aa8, false, LNd998w.osx7Pl0E(), IntCompanionObject.MAX_VALUE);
    }

    public static /* synthetic */ Iterator eszJ2B0a(LNd998w lNd998w, H8UuVVi h8UuVVi, CharSequence charSequence) {
        return new MY3jR(h8UuVVi, charSequence, lNd998w);
    }

    public static H8UuVVi ivfTYNl(char c10) {
        return osx7Pl0E(LNd998w.zDWsfFRp(c10));
    }

    public static H8UuVVi osx7Pl0E(final LNd998w lNd998w) {
        O5Z56VT6.uYRSwDm(lNd998w);
        return new H8UuVVi(new RFQ3AA8() { // from class: com.google.common.base.XR9Xco
            @Override // com.google.common.base.H8UuVVi.RFQ3AA8
            public final Iterator eszJ2B0a(H8UuVVi h8UuVVi, CharSequence charSequence) {
                return H8UuVVi.eszJ2B0a(lNd998w, h8UuVVi, charSequence);
            }
        });
    }

    public List dUI84(CharSequence charSequence) {
        O5Z56VT6.uYRSwDm(charSequence);
        Iterator itOZ7qYn = oZ7qYn(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itOZ7qYn.hasNext()) {
            arrayList.add((String) itOZ7qYn.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final Iterator oZ7qYn(CharSequence charSequence) {
        return this.eLbhX59K.eszJ2B0a(this, charSequence);
    }

    public H8UuVVi(RFQ3AA8 rfq3aa8, boolean z10, LNd998w lNd998w, int i10) {
        this.eLbhX59K = rfq3aa8;
        this.aXYSYCVY = z10;
        this.eszJ2B0a = lNd998w;
        this.zDWsfFRp = i10;
    }
}
