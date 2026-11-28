package androidx.compose.ui.focus;

import androidx.collection.ZTkvew3;
import androidx.compose.ui.node.Db8eU7XV;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS {
    public final Function0 aXYSYCVY;
    public final Function1 eszJ2B0a;
    public final androidx.collection.UjGBKKw eLbhX59K = ZTkvew3.eszJ2B0a();
    public final androidx.collection.UjGBKKw zDWsfFRp = ZTkvew3.eszJ2B0a();
    public final androidx.collection.UjGBKKw ivfTYNl = ZTkvew3.eszJ2B0a();
    public final androidx.collection.UjGBKKw osx7Pl0E = ZTkvew3.eszJ2B0a();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function0 {
        public MY3jR(Object obj) {
            super(0, obj, Bv3FS.class, "invalidateNodes", "invalidateNodes()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m190invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m190invoke() {
            ((Bv3FS) this.receiver).eLbhX59K();
        }
    }

    public Bv3FS(Function1 function1, Function0 function0) {
        this.eszJ2B0a = function1;
        this.aXYSYCVY = function0;
    }

    public final boolean aXYSYCVY() {
        return this.eLbhX59K.ivfTYNl() || this.ivfTYNl.ivfTYNl() || this.zDWsfFRp.ivfTYNl();
    }

    public final void dUI84(FocusTargetNode focusTargetNode) {
        zDWsfFRp(this.eLbhX59K, focusTargetNode);
    }

    /* JADX WARN: Code duplicated, block: B:85:0x0190  */
    public final void eLbhX59K() {
        char c10;
        long j10;
        long j11;
        int i10;
        long[] jArr;
        Object[] objArr;
        long[] jArr2;
        Object[] objArr2;
        long j12;
        int i11;
        ItX6BnZf itX6BnZfJ7Fl83;
        int i12;
        androidx.compose.runtime.collection.AAnYcst aAnYcst;
        Object[] objArr3;
        long j13;
        long j14;
        long[] jArr3;
        long[] jArr4;
        int i13;
        long[] jArr5;
        int i14;
        androidx.collection.UjGBKKw ujGBKKw = this.ivfTYNl;
        Object[] objArr4 = ujGBKKw.aXYSYCVY;
        long[] jArr6 = ujGBKKw.eszJ2B0a;
        int length = jArr6.length - 2;
        char c11 = 7;
        int i15 = 16;
        int i16 = 8;
        int i17 = 1;
        int i18 = 0;
        if (length >= 0) {
            int i19 = 0;
            j10 = 255;
            while (true) {
                long j15 = jArr6[i19];
                j11 = -9187201950435737472L;
                if ((((~j15) << c11) & j15 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i20 = 8 - ((~(i19 - length)) >>> 31);
                    int i21 = i18;
                    while (i21 < i20) {
                        if ((j15 & 255) < 128) {
                            JmXmcSi jmXmcSi = (JmXmcSi) objArr4[(i19 << 3) + i21];
                            if (jmXmcSi.wtGiK9b().aaT6EaG()) {
                                int iEszJ2B0a = Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN);
                                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8WtGiK9b = jmXmcSi.wtGiK9b();
                                androidx.compose.runtime.collection.AAnYcst aAnYcst2 = null;
                                while (rfq3aa8WtGiK9b != null) {
                                    if (rfq3aa8WtGiK9b instanceof FocusTargetNode) {
                                        this.eLbhX59K.oZ7qYn((FocusTargetNode) rfq3aa8WtGiK9b);
                                    } else if ((rfq3aa8WtGiK9b.lRish() & iEszJ2B0a) != 0 && (rfq3aa8WtGiK9b instanceof androidx.compose.ui.node.VVpVRy)) {
                                        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) rfq3aa8WtGiK9b).aJzbOa5L();
                                        i14 = i16;
                                        int i22 = i18;
                                        while (rfq3aa8AJzbOa5L != null) {
                                            if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                                i22++;
                                                if (i22 == i17) {
                                                    jArr6 = jArr6;
                                                    rfq3aa8WtGiK9b = rfq3aa8AJzbOa5L;
                                                } else {
                                                    androidx.compose.runtime.collection.AAnYcst aAnYcst3 = aAnYcst2 == null ? new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[i15], i18) : aAnYcst2;
                                                    if (rfq3aa8WtGiK9b != null) {
                                                        aAnYcst3.eLbhX59K(rfq3aa8WtGiK9b);
                                                        rfq3aa8WtGiK9b = null;
                                                    }
                                                    aAnYcst3.eLbhX59K(rfq3aa8AJzbOa5L);
                                                    aAnYcst2 = aAnYcst3;
                                                }
                                            } else {
                                                jArr6 = jArr6;
                                            }
                                            rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                                            jArr6 = jArr6;
                                            i17 = 1;
                                        }
                                        jArr5 = jArr6;
                                        int i23 = i17;
                                        if (i22 == i23) {
                                            i17 = i23;
                                            i16 = i14;
                                            jArr6 = jArr5;
                                        } else {
                                            rfq3aa8WtGiK9b = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst2);
                                            i16 = i14;
                                            jArr6 = jArr5;
                                            i17 = 1;
                                        }
                                    }
                                    jArr5 = jArr6;
                                    i14 = i16;
                                    rfq3aa8WtGiK9b = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst2);
                                    i16 = i14;
                                    jArr6 = jArr5;
                                    i17 = 1;
                                }
                                jArr4 = jArr6;
                                i13 = i16;
                                if (!jmXmcSi.wtGiK9b().aaT6EaG()) {
                                    throw new IllegalStateException("visitChildren called on an unattached node");
                                }
                                androidx.compose.runtime.collection.AAnYcst aAnYcst4 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[i15], i18);
                                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = jmXmcSi.wtGiK9b().fxjjp3L();
                                if (rfq3aa8Fxjjp3L == null) {
                                    androidx.compose.ui.node.Lx1jI.eLbhX59K(aAnYcst4, jmXmcSi.wtGiK9b());
                                } else {
                                    aAnYcst4.eLbhX59K(rfq3aa8Fxjjp3L);
                                }
                                while (aAnYcst4.eImdmIyv()) {
                                    androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8DUI84 = (androidx.compose.ui.JQAVH.RFQ3AA8) aAnYcst4.jdF33N(aAnYcst4.bsO5Vo() - 1);
                                    if ((rfq3aa8DUI84.zY0gbzI() & iEszJ2B0a) == 0) {
                                        androidx.compose.ui.node.Lx1jI.eLbhX59K(aAnYcst4, rfq3aa8DUI84);
                                    } else {
                                        while (rfq3aa8DUI84 != null) {
                                            if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0) {
                                                androidx.compose.runtime.collection.AAnYcst aAnYcst5 = null;
                                                while (rfq3aa8DUI84 != null) {
                                                    if (rfq3aa8DUI84 instanceof FocusTargetNode) {
                                                        this.eLbhX59K.oZ7qYn((FocusTargetNode) rfq3aa8DUI84);
                                                    } else {
                                                        if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0 && (rfq3aa8DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                                                            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L2 = ((androidx.compose.ui.node.VVpVRy) rfq3aa8DUI84).aJzbOa5L();
                                                            int i24 = i18;
                                                            while (rfq3aa8AJzbOa5L2 != null) {
                                                                if ((rfq3aa8AJzbOa5L2.lRish() & iEszJ2B0a) != 0) {
                                                                    i24++;
                                                                    if (i24 == 1) {
                                                                        rfq3aa8DUI84 = rfq3aa8AJzbOa5L2;
                                                                    } else {
                                                                        if (aAnYcst5 == null) {
                                                                            aAnYcst5 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[i15], 0);
                                                                        }
                                                                        if (rfq3aa8DUI84 != null) {
                                                                            aAnYcst5.eLbhX59K(rfq3aa8DUI84);
                                                                            rfq3aa8DUI84 = null;
                                                                        }
                                                                        aAnYcst5.eLbhX59K(rfq3aa8AJzbOa5L2);
                                                                    }
                                                                }
                                                                rfq3aa8AJzbOa5L2 = rfq3aa8AJzbOa5L2.fxjjp3L();
                                                                i15 = 16;
                                                            }
                                                            if (i24 == 1) {
                                                            }
                                                        }
                                                        i18 = 0;
                                                        i15 = 16;
                                                    }
                                                    rfq3aa8DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst5);
                                                    i18 = 0;
                                                    i15 = 16;
                                                }
                                                break;
                                            }
                                            rfq3aa8DUI84 = rfq3aa8DUI84.fxjjp3L();
                                            i18 = 0;
                                            i15 = 16;
                                        }
                                    }
                                }
                            } else {
                                jArr4 = jArr6;
                                i13 = i16;
                            }
                        } else {
                            jArr4 = jArr6;
                            i13 = i16;
                        }
                        j15 >>= i13;
                        i21++;
                        c11 = c11;
                        i16 = i13;
                        jArr6 = jArr4;
                        i17 = 1;
                        i18 = 0;
                        i15 = 16;
                    }
                    jArr3 = jArr6;
                    c10 = c11;
                    if (i20 != i16) {
                        break;
                    }
                } else {
                    jArr3 = jArr6;
                    c10 = c11;
                }
                if (i19 == length) {
                    break;
                }
                i19++;
                c11 = c10;
                jArr6 = jArr3;
                i17 = 1;
                i18 = 0;
                i15 = 16;
                i16 = 8;
            }
        } else {
            c10 = 7;
            j10 = 255;
            j11 = -9187201950435737472L;
        }
        this.ivfTYNl.uTIfLNK0();
        androidx.collection.UjGBKKw ujGBKKw2 = this.zDWsfFRp;
        Object[] objArr5 = ujGBKKw2.aXYSYCVY;
        long[] jArr7 = ujGBKKw2.eszJ2B0a;
        int length2 = jArr7.length - 2;
        if (length2 >= 0) {
            int i25 = 0;
            while (true) {
                long j16 = jArr7[i25];
                if ((((~j16) << c10) & j16 & j11) != j11) {
                    int i26 = 8 - ((~(i25 - length2)) >>> 31);
                    int i27 = 0;
                    while (i27 < i26) {
                        if ((j16 & j10) < 128) {
                            W7Cnq5 w7Cnq5 = (W7Cnq5) objArr5[(i25 << 3) + i27];
                            if (w7Cnq5.wtGiK9b().aaT6EaG()) {
                                int iEszJ2B0a2 = Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN);
                                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8WtGiK9b2 = w7Cnq5.wtGiK9b();
                                boolean z10 = false;
                                boolean z11 = true;
                                FocusTargetNode focusTargetNode = null;
                                androidx.compose.runtime.collection.AAnYcst aAnYcst6 = null;
                                while (rfq3aa8WtGiK9b2 != null) {
                                    long[] jArr8 = jArr7;
                                    if (rfq3aa8WtGiK9b2 instanceof FocusTargetNode) {
                                        FocusTargetNode focusTargetNode2 = (FocusTargetNode) rfq3aa8WtGiK9b2;
                                        if (focusTargetNode != null) {
                                            z10 = true;
                                        }
                                        if (this.eLbhX59K.eszJ2B0a(focusTargetNode2)) {
                                            this.osx7Pl0E.oZ7qYn(focusTargetNode2);
                                            z11 = false;
                                        }
                                        objArr3 = objArr5;
                                        j13 = j16;
                                        focusTargetNode = focusTargetNode2;
                                    } else if ((rfq3aa8WtGiK9b2.lRish() & iEszJ2B0a2) == 0 || !(rfq3aa8WtGiK9b2 instanceof androidx.compose.ui.node.VVpVRy)) {
                                        objArr3 = objArr5;
                                        j13 = j16;
                                    } else {
                                        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L3 = ((androidx.compose.ui.node.VVpVRy) rfq3aa8WtGiK9b2).aJzbOa5L();
                                        objArr3 = objArr5;
                                        int i28 = 0;
                                        while (rfq3aa8AJzbOa5L3 != null) {
                                            if ((rfq3aa8AJzbOa5L3.lRish() & iEszJ2B0a2) != 0) {
                                                i28++;
                                                j14 = j16;
                                                if (i28 == 1) {
                                                    rfq3aa8WtGiK9b2 = rfq3aa8AJzbOa5L3;
                                                } else {
                                                    androidx.compose.runtime.collection.AAnYcst aAnYcst7 = aAnYcst6 == null ? new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0) : aAnYcst6;
                                                    if (rfq3aa8WtGiK9b2 != null) {
                                                        aAnYcst7.eLbhX59K(rfq3aa8WtGiK9b2);
                                                        rfq3aa8WtGiK9b2 = null;
                                                    }
                                                    aAnYcst7.eLbhX59K(rfq3aa8AJzbOa5L3);
                                                    aAnYcst6 = aAnYcst7;
                                                    i28 = i28;
                                                }
                                            } else {
                                                j14 = j16;
                                            }
                                            rfq3aa8AJzbOa5L3 = rfq3aa8AJzbOa5L3.fxjjp3L();
                                            j16 = j14;
                                        }
                                        j13 = j16;
                                        if (i28 == 1) {
                                        }
                                        jArr7 = jArr8;
                                        objArr5 = objArr3;
                                        j16 = j13;
                                    }
                                    rfq3aa8WtGiK9b2 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst6);
                                    jArr7 = jArr8;
                                    objArr5 = objArr3;
                                    j16 = j13;
                                }
                                jArr2 = jArr7;
                                objArr2 = objArr5;
                                j12 = j16;
                                if (!w7Cnq5.wtGiK9b().aaT6EaG()) {
                                    throw new IllegalStateException("visitChildren called on an unattached node");
                                }
                                androidx.compose.runtime.collection.AAnYcst aAnYcst8 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L2 = w7Cnq5.wtGiK9b().fxjjp3L();
                                if (rfq3aa8Fxjjp3L2 == null) {
                                    androidx.compose.ui.node.Lx1jI.eLbhX59K(aAnYcst8, w7Cnq5.wtGiK9b());
                                } else {
                                    aAnYcst8.eLbhX59K(rfq3aa8Fxjjp3L2);
                                }
                                while (aAnYcst8.eImdmIyv()) {
                                    androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8DUI85 = (androidx.compose.ui.JQAVH.RFQ3AA8) aAnYcst8.jdF33N(aAnYcst8.bsO5Vo() - 1);
                                    if ((rfq3aa8DUI85.zY0gbzI() & iEszJ2B0a2) == 0) {
                                        androidx.compose.ui.node.Lx1jI.eLbhX59K(aAnYcst8, rfq3aa8DUI85);
                                    } else {
                                        while (true) {
                                            if (rfq3aa8DUI85 != null) {
                                                if ((rfq3aa8DUI85.lRish() & iEszJ2B0a2) != 0) {
                                                    androidx.compose.runtime.collection.AAnYcst aAnYcst9 = null;
                                                    while (rfq3aa8DUI85 != null) {
                                                        if (rfq3aa8DUI85 instanceof FocusTargetNode) {
                                                            FocusTargetNode focusTargetNode3 = (FocusTargetNode) rfq3aa8DUI85;
                                                            if (focusTargetNode != null) {
                                                                z10 = true;
                                                            }
                                                            if (this.eLbhX59K.eszJ2B0a(focusTargetNode3)) {
                                                                this.osx7Pl0E.oZ7qYn(focusTargetNode3);
                                                                z11 = false;
                                                            }
                                                            focusTargetNode = focusTargetNode3;
                                                        } else {
                                                            if ((rfq3aa8DUI85.lRish() & iEszJ2B0a2) != 0 && (rfq3aa8DUI85 instanceof androidx.compose.ui.node.VVpVRy)) {
                                                                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L4 = ((androidx.compose.ui.node.VVpVRy) rfq3aa8DUI85).aJzbOa5L();
                                                                int i29 = 0;
                                                                while (rfq3aa8AJzbOa5L4 != null) {
                                                                    if ((rfq3aa8AJzbOa5L4.lRish() & iEszJ2B0a2) != 0) {
                                                                        i29++;
                                                                        aAnYcst = aAnYcst8;
                                                                        if (i29 == 1) {
                                                                            rfq3aa8DUI85 = rfq3aa8AJzbOa5L4;
                                                                        } else {
                                                                            if (aAnYcst9 == null) {
                                                                                aAnYcst9 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                                                            }
                                                                            if (rfq3aa8DUI85 != null) {
                                                                                aAnYcst9.eLbhX59K(rfq3aa8DUI85);
                                                                                rfq3aa8DUI85 = null;
                                                                            }
                                                                            aAnYcst9.eLbhX59K(rfq3aa8AJzbOa5L4);
                                                                        }
                                                                        rfq3aa8AJzbOa5L4 = rfq3aa8AJzbOa5L4.fxjjp3L();
                                                                        aAnYcst8 = aAnYcst;
                                                                        i27 = i27;
                                                                    } else {
                                                                        aAnYcst = aAnYcst8;
                                                                    }
                                                                    i27 = i27;
                                                                    rfq3aa8AJzbOa5L4 = rfq3aa8AJzbOa5L4.fxjjp3L();
                                                                    aAnYcst8 = aAnYcst;
                                                                    i27 = i27;
                                                                }
                                                                aAnYcst8 = aAnYcst8;
                                                                i12 = i27;
                                                                if (i29 != 1) {
                                                                    rfq3aa8DUI85 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst9);
                                                                }
                                                            }
                                                            aAnYcst8 = aAnYcst8;
                                                            i27 = i12;
                                                        }
                                                        i12 = i27;
                                                        rfq3aa8DUI85 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst9);
                                                        aAnYcst8 = aAnYcst8;
                                                        i27 = i12;
                                                    }
                                                } else {
                                                    rfq3aa8DUI85 = rfq3aa8DUI85.fxjjp3L();
                                                    aAnYcst8 = aAnYcst8;
                                                }
                                            }
                                        }
                                    }
                                    aAnYcst8 = aAnYcst8;
                                    i27 = i27;
                                }
                                i11 = i27;
                                if (z11) {
                                    if (z10) {
                                        itX6BnZfJ7Fl83 = GU39Hcg.eszJ2B0a(w7Cnq5);
                                    } else if (focusTargetNode == null || (itX6BnZfJ7Fl83 = focusTargetNode.j7Fl83()) == null) {
                                        itX6BnZfJ7Fl83 = GMtmhHQ.Inactive;
                                    }
                                    w7Cnq5.o2Yc6s8(itX6BnZfJ7Fl83);
                                }
                            } else {
                                w7Cnq5.o2Yc6s8(GMtmhHQ.Inactive);
                                jArr2 = jArr7;
                                objArr2 = objArr5;
                                j12 = j16;
                                i11 = i27;
                            }
                        } else {
                            jArr2 = jArr7;
                            objArr2 = objArr5;
                            j12 = j16;
                            i11 = i27;
                        }
                        i27 = i11 + 1;
                        j16 = j12 >> 8;
                        jArr7 = jArr2;
                        objArr5 = objArr2;
                    }
                    jArr = jArr7;
                    objArr = objArr5;
                    i10 = 0;
                    if (i26 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr7;
                    objArr = objArr5;
                    i10 = 0;
                }
                if (i25 == length2) {
                    break;
                }
                i25++;
                jArr7 = jArr;
                objArr5 = objArr;
            }
        } else {
            i10 = 0;
        }
        this.zDWsfFRp.uTIfLNK0();
        androidx.collection.UjGBKKw ujGBKKw3 = this.eLbhX59K;
        Object[] objArr6 = ujGBKKw3.aXYSYCVY;
        long[] jArr9 = ujGBKKw3.eszJ2B0a;
        int length3 = jArr9.length - 2;
        if (length3 >= 0) {
            int i30 = i10;
            while (true) {
                long j17 = jArr9[i30];
                if ((((~j17) << c10) & j17 & j11) != j11) {
                    int i31 = 8 - ((~(i30 - length3)) >>> 31);
                    for (int i32 = i10; i32 < i31; i32++) {
                        if ((j17 & j10) < 128) {
                            FocusTargetNode focusTargetNode4 = (FocusTargetNode) objArr6[(i30 << 3) + i32];
                            if (focusTargetNode4.aaT6EaG()) {
                                GMtmhHQ gMtmhHQJ7Fl83 = focusTargetNode4.j7Fl83();
                                focusTargetNode4.xh7Miikf();
                                if (gMtmhHQJ7Fl83 != focusTargetNode4.j7Fl83() || this.osx7Pl0E.eszJ2B0a(focusTargetNode4)) {
                                    GU39Hcg.eLbhX59K(focusTargetNode4);
                                }
                            }
                        }
                        j17 >>= 8;
                    }
                    if (i31 != 8) {
                        break;
                    }
                }
                if (i30 == length3) {
                    break;
                } else {
                    i30++;
                }
            }
        }
        this.eLbhX59K.uTIfLNK0();
        this.osx7Pl0E.uTIfLNK0();
        this.aXYSYCVY.invoke();
        if (!this.ivfTYNl.zDWsfFRp()) {
            hery3p.MY3jR.aXYSYCVY("Unprocessed FocusProperties nodes");
        }
        if (!this.zDWsfFRp.zDWsfFRp()) {
            hery3p.MY3jR.aXYSYCVY("Unprocessed FocusEvent nodes");
        }
        if (this.eLbhX59K.zDWsfFRp()) {
            return;
        }
        hery3p.MY3jR.aXYSYCVY("Unprocessed FocusTarget nodes");
    }

    public final void ivfTYNl(W7Cnq5 w7Cnq5) {
        zDWsfFRp(this.zDWsfFRp, w7Cnq5);
    }

    public final void osx7Pl0E(JmXmcSi jmXmcSi) {
        zDWsfFRp(this.ivfTYNl, jmXmcSi);
    }

    public final void zDWsfFRp(androidx.collection.UjGBKKw ujGBKKw, Object obj) {
        if (ujGBKKw.oZ7qYn(obj) && this.eLbhX59K.eLbhX59K() + this.zDWsfFRp.eLbhX59K() + this.ivfTYNl.eLbhX59K() == 1) {
            this.eszJ2B0a.invoke(new MY3jR(this));
        }
    }
}
