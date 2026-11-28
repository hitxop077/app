package androidx.compose.foundation.text;

import android.view.KeyEvent;
import com.paytm.network.utils.RedirectTrail;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FsJiNjAN {
    public final androidx.compose.foundation.text.selection.ZKBAd aXYSYCVY;
    public final androidx.compose.ui.text.input.AfGFIA dUI84;
    public final androidx.compose.ui.text.input.CWlPQz9u eLbhX59K;
    public final PGzD6265 eszJ2B0a;
    public final boolean ivfTYNl;
    public final ROakya oZ7qYn;
    public final androidx.compose.foundation.text.selection.AfGFIA osx7Pl0E;
    public final int q1ORKN;
    public final Function1 qLLw0g;
    public final Lx1jI rjljd6i;
    public final boolean zDWsfFRp;
    public final JmXmcSi zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ O5Z56VT6 $command;
        final /* synthetic */ Ref.BooleanRef $consumed;
        final /* synthetic */ FsJiNjAN this$0;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.FsJiNjAN$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0383AAnYcst extends Lambda implements Function1 {
            public static final C0383AAnYcst INSTANCE = new C0383AAnYcst();

            public C0383AAnYcst() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.foundation.text.selection.GMtmhHQ) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.foundation.text.selection.GMtmhHQ gMtmhHQ) {
                gMtmhHQ.ceTXybVl();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class GU39Hcg extends Lambda implements Function1 {
            public static final GU39Hcg INSTANCE = new GU39Hcg();

            public GU39Hcg() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.ui.text.input.HicDZW invoke(androidx.compose.foundation.text.selection.GMtmhHQ gMtmhHQ) {
                Integer numOsx7Pl0E = gMtmhHQ.osx7Pl0E();
                if (numOsx7Pl0E != null) {
                    return new androidx.compose.ui.text.input.W7Cnq5(0, numOsx7Pl0E.intValue() - androidx.compose.ui.text.Kuh1mAB7.rjljd6i(gMtmhHQ.n84TFkA9()));
                }
                return null;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class HicDZW {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[O5Z56VT6.values().length];
                try {
                    iArr[O5Z56VT6.COPY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[O5Z56VT6.PASTE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[O5Z56VT6.CUT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[O5Z56VT6.LEFT_CHAR.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[O5Z56VT6.RIGHT_CHAR.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[O5Z56VT6.LEFT_WORD.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[O5Z56VT6.RIGHT_WORD.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[O5Z56VT6.PREV_PARAGRAPH.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[O5Z56VT6.NEXT_PARAGRAPH.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[O5Z56VT6.UP.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[O5Z56VT6.DOWN.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[O5Z56VT6.PAGE_UP.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[O5Z56VT6.PAGE_DOWN.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[O5Z56VT6.LINE_START.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[O5Z56VT6.LINE_END.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[O5Z56VT6.LINE_LEFT.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[O5Z56VT6.LINE_RIGHT.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr[O5Z56VT6.HOME.ordinal()] = 18;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr[O5Z56VT6.END.ordinal()] = 19;
                } catch (NoSuchFieldError unused19) {
                }
                try {
                    iArr[O5Z56VT6.DELETE_PREV_CHAR.ordinal()] = 20;
                } catch (NoSuchFieldError unused20) {
                }
                try {
                    iArr[O5Z56VT6.DELETE_NEXT_CHAR.ordinal()] = 21;
                } catch (NoSuchFieldError unused21) {
                }
                try {
                    iArr[O5Z56VT6.DELETE_PREV_WORD.ordinal()] = 22;
                } catch (NoSuchFieldError unused22) {
                }
                try {
                    iArr[O5Z56VT6.DELETE_NEXT_WORD.ordinal()] = 23;
                } catch (NoSuchFieldError unused23) {
                }
                try {
                    iArr[O5Z56VT6.DELETE_FROM_LINE_START.ordinal()] = 24;
                } catch (NoSuchFieldError unused24) {
                }
                try {
                    iArr[O5Z56VT6.DELETE_TO_LINE_END.ordinal()] = 25;
                } catch (NoSuchFieldError unused25) {
                }
                try {
                    iArr[O5Z56VT6.NEW_LINE.ordinal()] = 26;
                } catch (NoSuchFieldError unused26) {
                }
                try {
                    iArr[O5Z56VT6.TAB.ordinal()] = 27;
                } catch (NoSuchFieldError unused27) {
                }
                try {
                    iArr[O5Z56VT6.SELECT_ALL.ordinal()] = 28;
                } catch (NoSuchFieldError unused28) {
                }
                try {
                    iArr[O5Z56VT6.SELECT_LEFT_CHAR.ordinal()] = 29;
                } catch (NoSuchFieldError unused29) {
                }
                try {
                    iArr[O5Z56VT6.SELECT_RIGHT_CHAR.ordinal()] = 30;
                } catch (NoSuchFieldError unused30) {
                }
                try {
                    iArr[O5Z56VT6.SELECT_LEFT_WORD.ordinal()] = 31;
                } catch (NoSuchFieldError unused31) {
                }
                try {
                    iArr[O5Z56VT6.SELECT_RIGHT_WORD.ordinal()] = 32;
                } catch (NoSuchFieldError unused32) {
                }
                try {
                    iArr[O5Z56VT6.SELECT_PREV_PARAGRAPH.ordinal()] = 33;
                } catch (NoSuchFieldError unused33) {
                }
                try {
                    iArr[O5Z56VT6.SELECT_NEXT_PARAGRAPH.ordinal()] = 34;
                } catch (NoSuchFieldError unused34) {
                }
                try {
                    iArr[O5Z56VT6.SELECT_LINE_START.ordinal()] = 35;
                } catch (NoSuchFieldError unused35) {
                }
                try {
                    iArr[O5Z56VT6.SELECT_LINE_END.ordinal()] = 36;
                } catch (NoSuchFieldError unused36) {
                }
                try {
                    iArr[O5Z56VT6.SELECT_LINE_LEFT.ordinal()] = 37;
                } catch (NoSuchFieldError unused37) {
                }
                try {
                    iArr[O5Z56VT6.SELECT_LINE_RIGHT.ordinal()] = 38;
                } catch (NoSuchFieldError unused38) {
                }
                try {
                    iArr[O5Z56VT6.SELECT_UP.ordinal()] = 39;
                } catch (NoSuchFieldError unused39) {
                }
                try {
                    iArr[O5Z56VT6.SELECT_DOWN.ordinal()] = 40;
                } catch (NoSuchFieldError unused40) {
                }
                try {
                    iArr[O5Z56VT6.SELECT_PAGE_UP.ordinal()] = 41;
                } catch (NoSuchFieldError unused41) {
                }
                try {
                    iArr[O5Z56VT6.SELECT_PAGE_DOWN.ordinal()] = 42;
                } catch (NoSuchFieldError unused42) {
                }
                try {
                    iArr[O5Z56VT6.SELECT_HOME.ordinal()] = 43;
                } catch (NoSuchFieldError unused43) {
                }
                try {
                    iArr[O5Z56VT6.SELECT_END.ordinal()] = 44;
                } catch (NoSuchFieldError unused44) {
                }
                try {
                    iArr[O5Z56VT6.DESELECT.ordinal()] = 45;
                } catch (NoSuchFieldError unused45) {
                }
                try {
                    iArr[O5Z56VT6.UNDO.ordinal()] = 46;
                } catch (NoSuchFieldError unused46) {
                }
                try {
                    iArr[O5Z56VT6.REDO.ordinal()] = 47;
                } catch (NoSuchFieldError unused47) {
                }
                try {
                    iArr[O5Z56VT6.CHARACTER_PALETTE.ordinal()] = 48;
                } catch (NoSuchFieldError unused48) {
                }
                eszJ2B0a = iArr;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends Lambda implements Function1 {
            public static final LNd998w INSTANCE = new LNd998w();

            public LNd998w() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.ui.text.input.HicDZW invoke(androidx.compose.foundation.text.selection.GMtmhHQ gMtmhHQ) {
                int iQ1ORKN = gMtmhHQ.q1ORKN();
                if (iQ1ORKN != -1) {
                    return new androidx.compose.ui.text.input.W7Cnq5(0, iQ1ORKN - androidx.compose.ui.text.Kuh1mAB7.rjljd6i(gMtmhHQ.n84TFkA9()));
                }
                return null;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            public static final MY3jR INSTANCE = new MY3jR();

            public MY3jR() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.foundation.text.selection.GMtmhHQ) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.foundation.text.selection.GMtmhHQ gMtmhHQ) {
                gMtmhHQ.eTQUrp();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends Lambda implements Function1 {
            public static final N1vNRFSd INSTANCE = new N1vNRFSd();

            public N1vNRFSd() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.ui.text.input.HicDZW invoke(androidx.compose.foundation.text.selection.GMtmhHQ gMtmhHQ) {
                Integer numOyaOvpOs = gMtmhHQ.oyaOvpOs();
                if (numOyaOvpOs == null) {
                    return null;
                }
                return new androidx.compose.ui.text.input.W7Cnq5(androidx.compose.ui.text.Kuh1mAB7.rjljd6i(gMtmhHQ.n84TFkA9()) - numOyaOvpOs.intValue(), 0);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends Lambda implements Function1 {
            public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

            public RFQ3AA8() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.ui.text.input.HicDZW invoke(androidx.compose.foundation.text.selection.GMtmhHQ gMtmhHQ) {
                return new androidx.compose.ui.text.input.W7Cnq5(androidx.compose.ui.text.Kuh1mAB7.rjljd6i(gMtmhHQ.n84TFkA9()) - gMtmhHQ.rJCQt16(), 0);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class W7Cnq5 extends Lambda implements Function1 {
            public static final W7Cnq5 INSTANCE = new W7Cnq5();

            public W7Cnq5() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.ui.text.input.HicDZW invoke(androidx.compose.foundation.text.selection.GMtmhHQ gMtmhHQ) {
                Integer numRjljd6i = gMtmhHQ.rjljd6i();
                if (numRjljd6i == null) {
                    return null;
                }
                return new androidx.compose.ui.text.input.W7Cnq5(androidx.compose.ui.text.Kuh1mAB7.rjljd6i(gMtmhHQ.n84TFkA9()) - numRjljd6i.intValue(), 0);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b extends Lambda implements Function1 {
            public static final XbU7b INSTANCE = new XbU7b();

            public XbU7b() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.ui.text.input.HicDZW invoke(androidx.compose.foundation.text.selection.GMtmhHQ gMtmhHQ) {
                Integer numUTIfLNK0 = gMtmhHQ.uTIfLNK0();
                if (numUTIfLNK0 != null) {
                    return new androidx.compose.ui.text.input.W7Cnq5(0, numUTIfLNK0.intValue() - androidx.compose.ui.text.Kuh1mAB7.rjljd6i(gMtmhHQ.n84TFkA9()));
                }
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(O5Z56VT6 o5z56vt6, FsJiNjAN fsJiNjAN, Ref.BooleanRef booleanRef) {
            super(1);
            this.$command = o5z56vt6;
            this.this$0 = fsJiNjAN;
            this.$consumed = booleanRef;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.foundation.text.selection.GMtmhHQ) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.text.selection.GMtmhHQ gMtmhHQ) {
            androidx.compose.ui.text.input.CWlPQz9u cWlPQz9uDUI84;
            androidx.compose.ui.text.input.CWlPQz9u cWlPQz9uELbhX59K;
            switch (HicDZW.eszJ2B0a[this.$command.ordinal()]) {
                case 1:
                    this.this$0.oZ7qYn().yxejkub(false);
                    break;
                case 2:
                    this.this$0.oZ7qYn().hOK23P5();
                    break;
                case 3:
                    this.this$0.oZ7qYn().rtsRj();
                    break;
                case 4:
                    gMtmhHQ.aXYSYCVY(MY3jR.INSTANCE);
                    break;
                case 5:
                    gMtmhHQ.eLbhX59K(C0383AAnYcst.INSTANCE);
                    break;
                case 6:
                    gMtmhHQ.nyeBEo();
                    break;
                case 7:
                    gMtmhHQ.d3penA();
                    break;
                case 8:
                    gMtmhHQ.z3luKc();
                    break;
                case 9:
                    gMtmhHQ.jdF33N();
                    break;
                case 10:
                    gMtmhHQ.sVizei();
                    break;
                case 11:
                    gMtmhHQ.mK94T();
                    break;
                case 12:
                    gMtmhHQ.htsFy();
                    break;
                case 13:
                    gMtmhHQ.oqgjooY();
                    break;
                case 14:
                    gMtmhHQ.fIz14cTt();
                    break;
                case 15:
                    gMtmhHQ.sgXstV();
                    break;
                case 16:
                    gMtmhHQ.ydGaB1bU();
                    break;
                case 17:
                    gMtmhHQ.aNB31q();
                    break;
                case 18:
                    gMtmhHQ.myMyVU();
                    break;
                case 19:
                    gMtmhHQ.f4bPf();
                    break;
                case 20:
                    List listKOOHmYh = gMtmhHQ.kOOHmYh(RFQ3AA8.INSTANCE);
                    if (listKOOHmYh != null) {
                        this.this$0.osx7Pl0E(listKOOHmYh);
                    }
                    break;
                case 21:
                    List listKOOHmYh2 = gMtmhHQ.kOOHmYh(LNd998w.INSTANCE);
                    if (listKOOHmYh2 != null) {
                        this.this$0.osx7Pl0E(listKOOHmYh2);
                    }
                    break;
                case 22:
                    List listKOOHmYh3 = gMtmhHQ.kOOHmYh(N1vNRFSd.INSTANCE);
                    if (listKOOHmYh3 != null) {
                        this.this$0.osx7Pl0E(listKOOHmYh3);
                    }
                    break;
                case 23:
                    List listKOOHmYh4 = gMtmhHQ.kOOHmYh(XbU7b.INSTANCE);
                    if (listKOOHmYh4 != null) {
                        this.this$0.osx7Pl0E(listKOOHmYh4);
                    }
                    break;
                case 24:
                    List listKOOHmYh5 = gMtmhHQ.kOOHmYh(W7Cnq5.INSTANCE);
                    if (listKOOHmYh5 != null) {
                        this.this$0.osx7Pl0E(listKOOHmYh5);
                    }
                    break;
                case 25:
                    List listKOOHmYh6 = gMtmhHQ.kOOHmYh(GU39Hcg.INSTANCE);
                    if (listKOOHmYh6 != null) {
                        this.this$0.osx7Pl0E(listKOOHmYh6);
                    }
                    break;
                case 26:
                    if (!this.this$0.rjljd6i()) {
                        this.this$0.ivfTYNl(new androidx.compose.ui.text.input.MY3jR("\n", 1));
                    } else {
                        this.this$0.zPJpxWz().q1ORKN().invoke(androidx.compose.ui.text.input.NUIvmoc.zPJpxWz(this.this$0.q1ORKN));
                    }
                    break;
                case 27:
                    if (!this.this$0.rjljd6i()) {
                        this.this$0.ivfTYNl(new androidx.compose.ui.text.input.MY3jR("\t", 1));
                    } else {
                        this.$consumed.element = false;
                    }
                    break;
                case 28:
                    gMtmhHQ.m7KrVcu();
                    break;
                case 29:
                    ((androidx.compose.foundation.text.selection.GMtmhHQ) gMtmhHQ.eTQUrp()).rrOpSI();
                    break;
                case 30:
                    ((androidx.compose.foundation.text.selection.GMtmhHQ) gMtmhHQ.ceTXybVl()).rrOpSI();
                    break;
                case 31:
                    ((androidx.compose.foundation.text.selection.GMtmhHQ) gMtmhHQ.nyeBEo()).rrOpSI();
                    break;
                case 32:
                    ((androidx.compose.foundation.text.selection.GMtmhHQ) gMtmhHQ.d3penA()).rrOpSI();
                    break;
                case 33:
                    ((androidx.compose.foundation.text.selection.GMtmhHQ) gMtmhHQ.z3luKc()).rrOpSI();
                    break;
                case 34:
                    ((androidx.compose.foundation.text.selection.GMtmhHQ) gMtmhHQ.jdF33N()).rrOpSI();
                    break;
                case 35:
                    ((androidx.compose.foundation.text.selection.GMtmhHQ) gMtmhHQ.fIz14cTt()).rrOpSI();
                    break;
                case 36:
                    ((androidx.compose.foundation.text.selection.GMtmhHQ) gMtmhHQ.sgXstV()).rrOpSI();
                    break;
                case 37:
                    ((androidx.compose.foundation.text.selection.GMtmhHQ) gMtmhHQ.ydGaB1bU()).rrOpSI();
                    break;
                case 38:
                    ((androidx.compose.foundation.text.selection.GMtmhHQ) gMtmhHQ.aNB31q()).rrOpSI();
                    break;
                case 39:
                    ((androidx.compose.foundation.text.selection.GMtmhHQ) gMtmhHQ.sVizei()).rrOpSI();
                    break;
                case 40:
                    ((androidx.compose.foundation.text.selection.GMtmhHQ) gMtmhHQ.mK94T()).rrOpSI();
                    break;
                case 41:
                    gMtmhHQ.htsFy().rrOpSI();
                    break;
                case 42:
                    gMtmhHQ.oqgjooY().rrOpSI();
                    break;
                case 43:
                    ((androidx.compose.foundation.text.selection.GMtmhHQ) gMtmhHQ.myMyVU()).rrOpSI();
                    break;
                case 44:
                    ((androidx.compose.foundation.text.selection.GMtmhHQ) gMtmhHQ.f4bPf()).rrOpSI();
                    break;
                case 45:
                    gMtmhHQ.zDWsfFRp();
                    break;
                case 46:
                    ROakya rOakyaQLLw0g = this.this$0.qLLw0g();
                    if (rOakyaQLLw0g != null) {
                        rOakyaQLLw0g.aXYSYCVY(gMtmhHQ.wZvYQ());
                    }
                    ROakya rOakyaQLLw0g2 = this.this$0.qLLw0g();
                    if (rOakyaQLLw0g2 != null && (cWlPQz9uDUI84 = rOakyaQLLw0g2.dUI84()) != null) {
                        this.this$0.qLLw0g.invoke(cWlPQz9uDUI84);
                        break;
                    }
                    break;
                case 47:
                    ROakya rOakyaQLLw0g3 = this.this$0.qLLw0g();
                    if (rOakyaQLLw0g3 != null && (cWlPQz9uELbhX59K = rOakyaQLLw0g3.eLbhX59K()) != null) {
                        this.this$0.qLLw0g.invoke(cWlPQz9uELbhX59K);
                        break;
                    }
                    break;
                case 48:
                    AXWzg4r.aXYSYCVY();
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.text.input.CWlPQz9u) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u) {
        }
    }

    public /* synthetic */ FsJiNjAN(PGzD6265 pGzD6265, androidx.compose.foundation.text.selection.ZKBAd zKBAd, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, boolean z10, boolean z11, androidx.compose.foundation.text.selection.AfGFIA afGFIA, androidx.compose.ui.text.input.AfGFIA afGFIA2, ROakya rOakya, Lx1jI lx1jI, JmXmcSi jmXmcSi, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(pGzD6265, zKBAd, cWlPQz9u, z10, z11, afGFIA, afGFIA2, rOakya, lx1jI, jmXmcSi, function1, i10);
    }

    public final void dUI84(Function1 function1) {
        androidx.compose.foundation.text.selection.GMtmhHQ gMtmhHQ = new androidx.compose.foundation.text.selection.GMtmhHQ(this.eLbhX59K, this.dUI84, this.eszJ2B0a.zPJpxWz(), this.osx7Pl0E);
        function1.invoke(gMtmhHQ);
        if (androidx.compose.ui.text.Kuh1mAB7.dUI84(gMtmhHQ.n84TFkA9(), this.eLbhX59K.dUI84()) && Intrinsics.areEqual(gMtmhHQ.ivfTYNl(), this.eLbhX59K.ivfTYNl())) {
            return;
        }
        this.qLLw0g.invoke(gMtmhHQ.wZvYQ());
    }

    public final void ivfTYNl(androidx.compose.ui.text.input.HicDZW hicDZW) {
        osx7Pl0E(CollectionsKt.listOf(hicDZW));
    }

    public final androidx.compose.foundation.text.selection.ZKBAd oZ7qYn() {
        return this.aXYSYCVY;
    }

    public final void osx7Pl0E(List list) {
        androidx.compose.ui.text.input.Lx1jI lx1jIUYRSwDm = this.eszJ2B0a.uYRSwDm();
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        mutableList.add(0, new androidx.compose.ui.text.input.SFMiYa());
        this.qLLw0g.invoke(lx1jIUYRSwDm.aXYSYCVY(mutableList));
    }

    public final boolean q1ORKN(KeyEvent keyEvent) {
        O5Z56VT6 o5z56vt6EszJ2B0a;
        androidx.compose.ui.text.input.MY3jR mY3jRUTIfLNK0 = uTIfLNK0(keyEvent);
        if (mY3jRUTIfLNK0 != null) {
            if (!this.zDWsfFRp) {
                return false;
            }
            ivfTYNl(mY3jRUTIfLNK0);
            this.osx7Pl0E.aXYSYCVY();
            return true;
        }
        if (!ye1h9u.RFQ3AA8.ivfTYNl(ye1h9u.LNd998w.aXYSYCVY(keyEvent), ye1h9u.RFQ3AA8.eszJ2B0a.eszJ2B0a()) || (o5z56vt6EszJ2B0a = this.zPJpxWz.eszJ2B0a(keyEvent)) == null || (o5z56vt6EszJ2B0a.getEditsText() && !this.zDWsfFRp)) {
            return false;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        dUI84(new AAnYcst(o5z56vt6EszJ2B0a, this, booleanRef));
        ROakya rOakya = this.oZ7qYn;
        if (rOakya != null) {
            rOakya.eszJ2B0a();
        }
        return booleanRef.element;
    }

    public final ROakya qLLw0g() {
        return this.oZ7qYn;
    }

    public final boolean rjljd6i() {
        return this.ivfTYNl;
    }

    public final androidx.compose.ui.text.input.MY3jR uTIfLNK0(KeyEvent keyEvent) {
        Integer numEszJ2B0a;
        if (ECK8f.eszJ2B0a(keyEvent) && (numEszJ2B0a = this.rjljd6i.eszJ2B0a(keyEvent)) != null) {
            return new androidx.compose.ui.text.input.MY3jR(AfGFIA.eszJ2B0a(new StringBuilder(), numEszJ2B0a.intValue()).toString(), 1);
        }
        return null;
    }

    public final PGzD6265 zPJpxWz() {
        return this.eszJ2B0a;
    }

    public FsJiNjAN(PGzD6265 pGzD6265, androidx.compose.foundation.text.selection.ZKBAd zKBAd, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, boolean z10, boolean z11, androidx.compose.foundation.text.selection.AfGFIA afGFIA, androidx.compose.ui.text.input.AfGFIA afGFIA2, ROakya rOakya, Lx1jI lx1jI, JmXmcSi jmXmcSi, Function1 function1, int i10) {
        this.eszJ2B0a = pGzD6265;
        this.aXYSYCVY = zKBAd;
        this.eLbhX59K = cWlPQz9u;
        this.zDWsfFRp = z10;
        this.ivfTYNl = z11;
        this.osx7Pl0E = afGFIA;
        this.dUI84 = afGFIA2;
        this.oZ7qYn = rOakya;
        this.rjljd6i = lx1jI;
        this.zPJpxWz = jmXmcSi;
        this.qLLw0g = function1;
        this.q1ORKN = i10;
    }

    public /* synthetic */ FsJiNjAN(PGzD6265 pGzD6265, androidx.compose.foundation.text.selection.ZKBAd zKBAd, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, boolean z10, boolean z11, androidx.compose.foundation.text.selection.AfGFIA afGFIA, androidx.compose.ui.text.input.AfGFIA afGFIA2, ROakya rOakya, Lx1jI lx1jI, JmXmcSi jmXmcSi, Function1 function1, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(pGzD6265, zKBAd, (i11 & 4) != 0 ? new androidx.compose.ui.text.input.CWlPQz9u((String) null, 0L, (androidx.compose.ui.text.Kuh1mAB7) null, 7, (DefaultConstructorMarker) null) : cWlPQz9u, (i11 & 8) != 0 ? true : z10, (i11 & 16) != 0 ? false : z11, afGFIA, (i11 & 64) != 0 ? androidx.compose.ui.text.input.AfGFIA.eszJ2B0a.eszJ2B0a() : afGFIA2, (i11 & 128) != 0 ? null : rOakya, lx1jI, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? XR9Xco.eszJ2B0a() : jmXmcSi, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? MY3jR.INSTANCE : function1, i10, null);
    }
}
