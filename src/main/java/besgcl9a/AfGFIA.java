package besgcl9a;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AfGFIA implements Serializable {
    public static final MY3jR Companion = new MY3jR(null);
    private static final long serialVersionUID = 20160629001L;
    private final HashMap<besgcl9a.MY3jR, List<LNd998w>> events;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Serializable {
        public static final MY3jR Companion = new MY3jR(null);
        private static final long serialVersionUID = 20160629001L;
        private final HashMap<besgcl9a.MY3jR, List<LNd998w>> proxyEvents;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public MY3jR() {
            }
        }

        public AAnYcst(HashMap<besgcl9a.MY3jR, List<LNd998w>> proxyEvents) {
            Intrinsics.checkNotNullParameter(proxyEvents, "proxyEvents");
            this.proxyEvents = proxyEvents;
        }

        private final Object readResolve() throws ObjectStreamException {
            return new AfGFIA(this.proxyEvents);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public AfGFIA() {
        this.events = new HashMap<>();
    }

    private final Object writeReplace() throws ObjectStreamException {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            return new AAnYcst(this.events);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final void addEvents(besgcl9a.MY3jR accessTokenAppIdPair, List<LNd998w> appEvents) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppIdPair, "accessTokenAppIdPair");
            Intrinsics.checkNotNullParameter(appEvents, "appEvents");
            if (!this.events.containsKey(accessTokenAppIdPair)) {
                this.events.put(accessTokenAppIdPair, CollectionsKt.toMutableList((Collection) appEvents));
                return;
            }
            List<LNd998w> list = this.events.get(accessTokenAppIdPair);
            if (list == null) {
                return;
            }
            list.addAll(appEvents);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final boolean containsKey(besgcl9a.MY3jR accessTokenAppIdPair) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppIdPair, "accessTokenAppIdPair");
            return this.events.containsKey(accessTokenAppIdPair);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }

    public final Set<Map.Entry<besgcl9a.MY3jR, List<LNd998w>>> entrySet() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            Set<Map.Entry<besgcl9a.MY3jR, List<LNd998w>>> setEntrySet = this.events.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "events.entries");
            return setEntrySet;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final List<LNd998w> get(besgcl9a.MY3jR accessTokenAppIdPair) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppIdPair, "accessTokenAppIdPair");
            return this.events.get(accessTokenAppIdPair);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final Set<besgcl9a.MY3jR> keySet() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            Set<besgcl9a.MY3jR> setKeySet = this.events.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "events.keys");
            return setKeySet;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public AfGFIA(HashMap<besgcl9a.MY3jR, List<LNd998w>> appEventMap) {
        Intrinsics.checkNotNullParameter(appEventMap, "appEventMap");
        HashMap<besgcl9a.MY3jR, List<LNd998w>> map = new HashMap<>();
        this.events = map;
        map.putAll(appEventMap);
    }
}
