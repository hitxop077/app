package androidx.compose.foundation.text;

import android.view.KeyEvent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Jg4Z0Io9 {
    public static final JmXmcSi eszJ2B0a = new RFQ3AA8(eszJ2B0a(new PropertyReference1Impl() { // from class: androidx.compose.foundation.text.Jg4Z0Io9.AAnYcst
        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return Boolean.valueOf(ye1h9u.LNd998w.ivfTYNl(((ye1h9u.AAnYcst) obj).osx7Pl0E()));
        }
    }));

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements JmXmcSi {
        public final /* synthetic */ Function1 eszJ2B0a;

        public MY3jR(Function1 function1) {
            this.eszJ2B0a = function1;
        }

        @Override // androidx.compose.foundation.text.JmXmcSi
        public O5Z56VT6 eszJ2B0a(KeyEvent keyEvent) {
            if (((Boolean) this.eszJ2B0a.invoke(ye1h9u.AAnYcst.eszJ2B0a(keyEvent))).booleanValue() && ye1h9u.LNd998w.osx7Pl0E(keyEvent)) {
                if (ye1h9u.MY3jR.mTWLV(ye1h9u.LNd998w.eszJ2B0a(keyEvent), ZKBAd.eszJ2B0a.c1pvtY())) {
                    return O5Z56VT6.REDO;
                }
                return null;
            }
            if (((Boolean) this.eszJ2B0a.invoke(ye1h9u.AAnYcst.eszJ2B0a(keyEvent))).booleanValue()) {
                long jEszJ2B0a = ye1h9u.LNd998w.eszJ2B0a(keyEvent);
                ZKBAd zKBAd = ZKBAd.eszJ2B0a;
                if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a, zKBAd.zDWsfFRp()) ? true : ye1h9u.MY3jR.mTWLV(jEszJ2B0a, zKBAd.uYRSwDm())) {
                    return O5Z56VT6.COPY;
                }
                if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a, zKBAd.n84TFkA9())) {
                    return O5Z56VT6.PASTE;
                }
                if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a, zKBAd.bsO5Vo())) {
                    return O5Z56VT6.CUT;
                }
                if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a, zKBAd.eszJ2B0a())) {
                    return O5Z56VT6.SELECT_ALL;
                }
                if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a, zKBAd.sMxPLer())) {
                    return O5Z56VT6.REDO;
                }
                if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a, zKBAd.c1pvtY())) {
                    return O5Z56VT6.UNDO;
                }
                return null;
            }
            if (ye1h9u.LNd998w.ivfTYNl(keyEvent)) {
                return null;
            }
            if (ye1h9u.LNd998w.osx7Pl0E(keyEvent)) {
                long jEszJ2B0a2 = ye1h9u.LNd998w.eszJ2B0a(keyEvent);
                ZKBAd zKBAd2 = ZKBAd.eszJ2B0a;
                if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a2, zKBAd2.rjljd6i())) {
                    return O5Z56VT6.SELECT_LEFT_CHAR;
                }
                if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a2, zKBAd2.zPJpxWz())) {
                    return O5Z56VT6.SELECT_RIGHT_CHAR;
                }
                if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a2, zKBAd2.qLLw0g())) {
                    return O5Z56VT6.SELECT_UP;
                }
                if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a2, zKBAd2.oZ7qYn())) {
                    return O5Z56VT6.SELECT_DOWN;
                }
                if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a2, zKBAd2.jAM6dcNA())) {
                    return O5Z56VT6.SELECT_PAGE_UP;
                }
                if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a2, zKBAd2.rJCQt16())) {
                    return O5Z56VT6.SELECT_PAGE_DOWN;
                }
                if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a2, zKBAd2.mTWLV())) {
                    return O5Z56VT6.SELECT_LINE_START;
                }
                if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a2, zKBAd2.yxejkub())) {
                    return O5Z56VT6.SELECT_LINE_END;
                }
                if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a2, zKBAd2.uYRSwDm())) {
                    return O5Z56VT6.PASTE;
                }
                return null;
            }
            long jEszJ2B0a3 = ye1h9u.LNd998w.eszJ2B0a(keyEvent);
            ZKBAd zKBAd3 = ZKBAd.eszJ2B0a;
            if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a3, zKBAd3.rjljd6i())) {
                return O5Z56VT6.LEFT_CHAR;
            }
            if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a3, zKBAd3.zPJpxWz())) {
                return O5Z56VT6.RIGHT_CHAR;
            }
            if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a3, zKBAd3.qLLw0g())) {
                return O5Z56VT6.UP;
            }
            if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a3, zKBAd3.oZ7qYn())) {
                return O5Z56VT6.DOWN;
            }
            if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a3, zKBAd3.jAM6dcNA())) {
                return O5Z56VT6.PAGE_UP;
            }
            if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a3, zKBAd3.rJCQt16())) {
                return O5Z56VT6.PAGE_DOWN;
            }
            if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a3, zKBAd3.mTWLV())) {
                return O5Z56VT6.LINE_START;
            }
            if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a3, zKBAd3.yxejkub())) {
                return O5Z56VT6.LINE_END;
            }
            if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a3, zKBAd3.q1ORKN())) {
                return O5Z56VT6.NEW_LINE;
            }
            if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a3, zKBAd3.eLbhX59K())) {
                return O5Z56VT6.DELETE_PREV_CHAR;
            }
            if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a3, zKBAd3.dUI84())) {
                return O5Z56VT6.DELETE_NEXT_CHAR;
            }
            if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a3, zKBAd3.rtsRj())) {
                return O5Z56VT6.PASTE;
            }
            if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a3, zKBAd3.osx7Pl0E())) {
                return O5Z56VT6.CUT;
            }
            if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a3, zKBAd3.ivfTYNl())) {
                return O5Z56VT6.COPY;
            }
            if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a3, zKBAd3.oyaOvpOs())) {
                return O5Z56VT6.TAB;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements JmXmcSi {
        public final /* synthetic */ JmXmcSi eszJ2B0a;

        public RFQ3AA8(JmXmcSi jmXmcSi) {
            this.eszJ2B0a = jmXmcSi;
        }

        @Override // androidx.compose.foundation.text.JmXmcSi
        public O5Z56VT6 eszJ2B0a(KeyEvent keyEvent) {
            O5Z56VT6 o5z56vt6 = null;
            if (ye1h9u.LNd998w.osx7Pl0E(keyEvent) && ye1h9u.LNd998w.ivfTYNl(keyEvent)) {
                long jEszJ2B0a = ye1h9u.LNd998w.eszJ2B0a(keyEvent);
                ZKBAd zKBAd = ZKBAd.eszJ2B0a;
                if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a, zKBAd.rjljd6i())) {
                    o5z56vt6 = O5Z56VT6.SELECT_LEFT_WORD;
                } else if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a, zKBAd.zPJpxWz())) {
                    o5z56vt6 = O5Z56VT6.SELECT_RIGHT_WORD;
                } else if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a, zKBAd.qLLw0g())) {
                    o5z56vt6 = O5Z56VT6.SELECT_PREV_PARAGRAPH;
                } else if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a, zKBAd.oZ7qYn())) {
                    o5z56vt6 = O5Z56VT6.SELECT_NEXT_PARAGRAPH;
                }
            } else if (ye1h9u.LNd998w.ivfTYNl(keyEvent)) {
                long jEszJ2B0a2 = ye1h9u.LNd998w.eszJ2B0a(keyEvent);
                ZKBAd zKBAd2 = ZKBAd.eszJ2B0a;
                if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a2, zKBAd2.rjljd6i())) {
                    o5z56vt6 = O5Z56VT6.LEFT_WORD;
                } else if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a2, zKBAd2.zPJpxWz())) {
                    o5z56vt6 = O5Z56VT6.RIGHT_WORD;
                } else if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a2, zKBAd2.qLLw0g())) {
                    o5z56vt6 = O5Z56VT6.PREV_PARAGRAPH;
                } else if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a2, zKBAd2.oZ7qYn())) {
                    o5z56vt6 = O5Z56VT6.NEXT_PARAGRAPH;
                } else if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a2, zKBAd2.uTIfLNK0())) {
                    o5z56vt6 = O5Z56VT6.DELETE_PREV_CHAR;
                } else if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a2, zKBAd2.dUI84())) {
                    o5z56vt6 = O5Z56VT6.DELETE_NEXT_WORD;
                } else if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a2, zKBAd2.eLbhX59K())) {
                    o5z56vt6 = O5Z56VT6.DELETE_PREV_WORD;
                } else if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a2, zKBAd2.aXYSYCVY())) {
                    o5z56vt6 = O5Z56VT6.DESELECT;
                }
            } else if (ye1h9u.LNd998w.osx7Pl0E(keyEvent)) {
                long jEszJ2B0a3 = ye1h9u.LNd998w.eszJ2B0a(keyEvent);
                ZKBAd zKBAd3 = ZKBAd.eszJ2B0a;
                if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a3, zKBAd3.mTWLV())) {
                    o5z56vt6 = O5Z56VT6.SELECT_LINE_LEFT;
                } else if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a3, zKBAd3.yxejkub())) {
                    o5z56vt6 = O5Z56VT6.SELECT_LINE_RIGHT;
                }
            } else if (ye1h9u.LNd998w.zDWsfFRp(keyEvent)) {
                long jEszJ2B0a4 = ye1h9u.LNd998w.eszJ2B0a(keyEvent);
                ZKBAd zKBAd4 = ZKBAd.eszJ2B0a;
                if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a4, zKBAd4.eLbhX59K())) {
                    o5z56vt6 = O5Z56VT6.DELETE_FROM_LINE_START;
                } else if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a4, zKBAd4.dUI84())) {
                    o5z56vt6 = O5Z56VT6.DELETE_TO_LINE_END;
                }
            }
            return o5z56vt6 == null ? this.eszJ2B0a.eszJ2B0a(keyEvent) : o5z56vt6;
        }
    }

    public static final JmXmcSi aXYSYCVY() {
        return eszJ2B0a;
    }

    public static final JmXmcSi eszJ2B0a(Function1 function1) {
        return new MY3jR(function1);
    }
}
