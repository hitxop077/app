package androidx.compose.ui.platform;

import android.os.Parcel;
import android.util.Base64;
import androidx.compose.ui.graphics.IY86dI;
import kotlin.ULong;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IJQvNt {
    public final Parcel eszJ2B0a;

    public IJQvNt(String str) {
        Parcel parcelObtain = Parcel.obtain();
        this.eszJ2B0a = parcelObtain;
        byte[] bArrDecode = Base64.decode(str, 0);
        parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
        parcelObtain.setDataPosition(0);
    }

    public final float aXYSYCVY() {
        return androidx.compose.ui.text.style.MY3jR.ivfTYNl(ivfTYNl());
    }

    public final int dUI84() {
        byte bELbhX59K = eLbhX59K();
        if (bELbhX59K == 0) {
            return androidx.compose.ui.text.font.PGzD6265.aXYSYCVY.aXYSYCVY();
        }
        if (bELbhX59K == 1) {
            return androidx.compose.ui.text.font.PGzD6265.aXYSYCVY.eszJ2B0a();
        }
        if (bELbhX59K == 3) {
            return androidx.compose.ui.text.font.PGzD6265.aXYSYCVY.eLbhX59K();
        }
        return bELbhX59K == 2 ? androidx.compose.ui.text.font.PGzD6265.aXYSYCVY.zDWsfFRp() : androidx.compose.ui.text.font.PGzD6265.aXYSYCVY.aXYSYCVY();
    }

    public final byte eLbhX59K() {
        return this.eszJ2B0a.readByte();
    }

    public final int eszJ2B0a() {
        return this.eszJ2B0a.dataAvail();
    }

    public final float ivfTYNl() {
        return this.eszJ2B0a.readFloat();
    }

    public final long mTWLV() {
        return ULong.m603constructorimpl(this.eszJ2B0a.readLong());
    }

    public final androidx.compose.ui.text.font.ZKBAd oZ7qYn() {
        return new androidx.compose.ui.text.font.ZKBAd(rjljd6i());
    }

    public final int osx7Pl0E() {
        byte bELbhX59K = eLbhX59K();
        if (bELbhX59K == 0) {
            return androidx.compose.ui.text.font.IMpOqqn.aXYSYCVY.aXYSYCVY();
        }
        return bELbhX59K == 1 ? androidx.compose.ui.text.font.IMpOqqn.aXYSYCVY.eszJ2B0a() : androidx.compose.ui.text.font.IMpOqqn.aXYSYCVY.aXYSYCVY();
    }

    public final String q1ORKN() {
        return this.eszJ2B0a.readString();
    }

    public final androidx.compose.ui.text.EY5bX qLLw0g() {
        PI2oT3rO pI2oT3rO = new PI2oT3rO(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 16383, null);
        while (this.eszJ2B0a.dataAvail() > 1) {
            byte bELbhX59K = eLbhX59K();
            if (bELbhX59K != 1) {
                if (bELbhX59K != 2) {
                    if (bELbhX59K != 3) {
                        if (bELbhX59K != 4) {
                            if (bELbhX59K != 5) {
                                if (bELbhX59K != 6) {
                                    if (bELbhX59K != 7) {
                                        if (bELbhX59K != 8) {
                                            if (bELbhX59K != 9) {
                                                if (bELbhX59K != 10) {
                                                    if (bELbhX59K != 11) {
                                                        if (bELbhX59K == 12) {
                                                            if (eszJ2B0a() < 20) {
                                                                break;
                                                            }
                                                            pI2oT3rO.zPJpxWz(zPJpxWz());
                                                        } else {
                                                            continue;
                                                        }
                                                    } else {
                                                        if (eszJ2B0a() < 4) {
                                                            break;
                                                        }
                                                        pI2oT3rO.qLLw0g(uTIfLNK0());
                                                    }
                                                } else {
                                                    if (eszJ2B0a() < 8) {
                                                        break;
                                                    }
                                                    pI2oT3rO.eszJ2B0a(zDWsfFRp());
                                                }
                                            } else {
                                                if (eszJ2B0a() < 8) {
                                                    break;
                                                }
                                                pI2oT3rO.q1ORKN(uYRSwDm());
                                            }
                                        } else {
                                            if (eszJ2B0a() < 4) {
                                                break;
                                            }
                                            pI2oT3rO.aXYSYCVY(androidx.compose.ui.text.style.MY3jR.zDWsfFRp(aXYSYCVY()));
                                        }
                                    } else {
                                        if (eszJ2B0a() < 5) {
                                            break;
                                        }
                                        pI2oT3rO.rjljd6i(yxejkub());
                                    }
                                } else {
                                    pI2oT3rO.zDWsfFRp(q1ORKN());
                                }
                            } else {
                                if (eszJ2B0a() < 1) {
                                    break;
                                }
                                pI2oT3rO.dUI84(androidx.compose.ui.text.font.PGzD6265.ivfTYNl(dUI84()));
                            }
                        } else {
                            if (eszJ2B0a() < 1) {
                                break;
                            }
                            pI2oT3rO.osx7Pl0E(androidx.compose.ui.text.font.IMpOqqn.eLbhX59K(osx7Pl0E()));
                        }
                    } else {
                        if (eszJ2B0a() < 4) {
                            break;
                        }
                        pI2oT3rO.oZ7qYn(oZ7qYn());
                    }
                } else {
                    if (eszJ2B0a() < 5) {
                        break;
                    }
                    pI2oT3rO.ivfTYNl(yxejkub());
                }
            } else {
                if (eszJ2B0a() < 8) {
                    break;
                }
                pI2oT3rO.eLbhX59K(zDWsfFRp());
            }
        }
        return pI2oT3rO.uTIfLNK0();
    }

    public final int rjljd6i() {
        return this.eszJ2B0a.readInt();
    }

    public final androidx.compose.ui.text.style.Lx1jI uTIfLNK0() {
        int iRjljd6i = rjljd6i();
        androidx.compose.ui.text.style.Lx1jI.MY3jR mY3jR = androidx.compose.ui.text.style.Lx1jI.aXYSYCVY;
        boolean z10 = (mY3jR.aXYSYCVY().ivfTYNl() & iRjljd6i) != 0;
        boolean z11 = (iRjljd6i & mY3jR.zDWsfFRp().ivfTYNl()) != 0;
        if (z10 && z11) {
            return mY3jR.eszJ2B0a(CollectionsKt.listOf((Object[]) new androidx.compose.ui.text.style.Lx1jI[]{mY3jR.aXYSYCVY(), mY3jR.zDWsfFRp()}));
        }
        if (z10) {
            return mY3jR.aXYSYCVY();
        }
        return z11 ? mY3jR.zDWsfFRp() : mY3jR.eLbhX59K();
    }

    public final androidx.compose.ui.text.style.U080F uYRSwDm() {
        return new androidx.compose.ui.text.style.U080F(ivfTYNl(), ivfTYNl());
    }

    public final long yxejkub() {
        long jEszJ2B0a;
        byte bELbhX59K = eLbhX59K();
        if (bELbhX59K == 1) {
            jEszJ2B0a = fxz8mb.H8UuVVi.aXYSYCVY.aXYSYCVY();
        } else {
            jEszJ2B0a = bELbhX59K == 2 ? fxz8mb.H8UuVVi.aXYSYCVY.eszJ2B0a() : fxz8mb.H8UuVVi.aXYSYCVY.eLbhX59K();
        }
        return fxz8mb.H8UuVVi.dUI84(jEszJ2B0a, fxz8mb.H8UuVVi.aXYSYCVY.eLbhX59K()) ? fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a() : fxz8mb.XR9Xco.eszJ2B0a(ivfTYNl(), jEszJ2B0a);
    }

    public final long zDWsfFRp() {
        return androidx.compose.ui.graphics.ANa7XE.zPJpxWz(mTWLV());
    }

    public final IY86dI zPJpxWz() {
        return new IY86dI(zDWsfFRp(), fu36n3.GU39Hcg.eszJ2B0a(ivfTYNl(), ivfTYNl()), ivfTYNl(), null);
    }
}
