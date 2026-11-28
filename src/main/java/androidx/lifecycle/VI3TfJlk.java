package androidx.lifecycle;

import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class VI3TfJlk {
    public androidx.lifecycle.AAnYcst eszJ2B0a = new androidx.lifecycle.AAnYcst(null);

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        DESTROYED,
        INITIALIZED,
        CREATED,
        STARTED,
        RESUMED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }

        public final boolean isAtLeast(AAnYcst state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return compareTo(state) >= 0;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        ON_CREATE,
        ON_START,
        ON_RESUME,
        ON_PAUSE,
        ON_STOP,
        ON_DESTROY,
        ON_ANY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        public static final C0607MY3jR Companion = new C0607MY3jR(null);

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class AAnYcst {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[MY3jR.values().length];
                try {
                    iArr[MY3jR.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MY3jR.ON_STOP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[MY3jR.ON_START.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[MY3jR.ON_PAUSE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[MY3jR.ON_RESUME.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[MY3jR.ON_DESTROY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[MY3jR.ON_ANY.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                eszJ2B0a = iArr;
            }
        }

        /* JADX INFO: renamed from: androidx.lifecycle.VI3TfJlk$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0607MY3jR {

            /* JADX INFO: renamed from: androidx.lifecycle.VI3TfJlk$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C0608MY3jR {
                public static final /* synthetic */ int[] eszJ2B0a;

                static {
                    int[] iArr = new int[AAnYcst.values().length];
                    try {
                        iArr[AAnYcst.CREATED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[AAnYcst.STARTED.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[AAnYcst.RESUMED.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[AAnYcst.DESTROYED.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[AAnYcst.INITIALIZED.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    eszJ2B0a = iArr;
                }
            }

            public /* synthetic */ C0607MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final MY3jR aXYSYCVY(AAnYcst state) {
                Intrinsics.checkNotNullParameter(state, "state");
                int i10 = C0608MY3jR.eszJ2B0a[state.ordinal()];
                if (i10 == 1) {
                    return MY3jR.ON_STOP;
                }
                if (i10 == 2) {
                    return MY3jR.ON_PAUSE;
                }
                if (i10 != 4) {
                    return null;
                }
                return MY3jR.ON_DESTROY;
            }

            public final MY3jR eLbhX59K(AAnYcst state) {
                Intrinsics.checkNotNullParameter(state, "state");
                int i10 = C0608MY3jR.eszJ2B0a[state.ordinal()];
                if (i10 == 1) {
                    return MY3jR.ON_START;
                }
                if (i10 == 2) {
                    return MY3jR.ON_RESUME;
                }
                if (i10 != 5) {
                    return null;
                }
                return MY3jR.ON_CREATE;
            }

            public final MY3jR eszJ2B0a(AAnYcst state) {
                Intrinsics.checkNotNullParameter(state, "state");
                int i10 = C0608MY3jR.eszJ2B0a[state.ordinal()];
                if (i10 == 1) {
                    return MY3jR.ON_DESTROY;
                }
                if (i10 == 2) {
                    return MY3jR.ON_STOP;
                }
                if (i10 != 3) {
                    return null;
                }
                return MY3jR.ON_PAUSE;
            }

            public final MY3jR zDWsfFRp(AAnYcst state) {
                Intrinsics.checkNotNullParameter(state, "state");
                int i10 = C0608MY3jR.eszJ2B0a[state.ordinal()];
                if (i10 == 1) {
                    return MY3jR.ON_CREATE;
                }
                if (i10 == 2) {
                    return MY3jR.ON_START;
                }
                if (i10 != 3) {
                    return null;
                }
                return MY3jR.ON_RESUME;
            }

            public C0607MY3jR() {
            }
        }

        @JvmStatic
        public static final MY3jR downFrom(AAnYcst aAnYcst) {
            return Companion.eszJ2B0a(aAnYcst);
        }

        @JvmStatic
        public static final MY3jR downTo(AAnYcst aAnYcst) {
            return Companion.aXYSYCVY(aAnYcst);
        }

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }

        @JvmStatic
        public static final MY3jR upFrom(AAnYcst aAnYcst) {
            return Companion.eLbhX59K(aAnYcst);
        }

        @JvmStatic
        public static final MY3jR upTo(AAnYcst aAnYcst) {
            return Companion.zDWsfFRp(aAnYcst);
        }

        public final AAnYcst getTargetState() {
            switch (AAnYcst.eszJ2B0a[ordinal()]) {
                case 1:
                case 2:
                    return AAnYcst.CREATED;
                case 3:
                case 4:
                    return AAnYcst.STARTED;
                case 5:
                    return AAnYcst.RESUMED;
                case 6:
                    return AAnYcst.DESTROYED;
                case 7:
                    throw new IllegalArgumentException(this + " has no target state");
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    public abstract AAnYcst aXYSYCVY();

    public final androidx.lifecycle.AAnYcst eLbhX59K() {
        return this.eszJ2B0a;
    }

    public abstract void eszJ2B0a(LksRT6 lksRT6);

    public abstract void zDWsfFRp(LksRT6 lksRT6);
}
