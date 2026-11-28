package p268in;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public final String aXYSYCVY;
    public Map eLbhX59K;
    public final List eszJ2B0a;
    public boolean zDWsfFRp;

    public MY3jR(List consentList) {
        Intrinsics.checkNotNullParameter(consentList, "consentList");
        this.eszJ2B0a = consentList;
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.aXYSYCVY = simpleName;
    }

    public static /* synthetic */ void ivfTYNl(MY3jR mY3jR, Function2 function2, Function0 function0, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: performActions");
        }
        if ((i10 & 1) != 0) {
            function2 = null;
        }
        if ((i10 & 2) != 0) {
            function0 = null;
        }
        mY3jR.zDWsfFRp(function2, function0);
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public void eLbhX59K(Map consentStatusMap) {
        Intrinsics.checkNotNullParameter(consentStatusMap, "consentStatusMap");
        eszJ2B0a(consentStatusMap);
    }

    public final void eszJ2B0a(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (this.eszJ2B0a.contains((String) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.eLbhX59K = linkedHashMap;
        this.zDWsfFRp = !linkedHashMap.isEmpty();
        Map map2 = this.eLbhX59K;
        if (map2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("changedConsents");
            map2 = null;
        }
        Objects.toString(map2);
    }

    public final void zDWsfFRp(Function2 function2, Function0 function0) {
        if (this.zDWsfFRp) {
            if (function2 != null) {
                Map map = this.eLbhX59K;
                if (map == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("changedConsents");
                    map = null;
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    Boolean bool = (Boolean) entry.getValue();
                    bool.booleanValue();
                    function2.invoke(str, bool);
                }
            }
            if (function0 != null) {
                function0.invoke();
            }
        }
    }
}
