package androidx.room;

import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface B7egvu extends XR9Xco {

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        DEFERRED,
        IMMEDIATE,
        EXCLUSIVE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    Object eLbhX59K(MY3jR mY3jR, Function2 function2, Continuation continuation);

    Object zDWsfFRp(Continuation continuation);
}
