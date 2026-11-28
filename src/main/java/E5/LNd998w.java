package E5;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LNd998w {
    /* JADX WARN: Code duplicated, block: B:32:0x0089  */
    public static final boolean aXYSYCVY(List list, String brand, String model) {
        boolean zEquals;
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(model, "model");
        if (list != null && !list.isEmpty() && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (StringsKt.isBlank(str)) {
                    zEquals = false;
                } else if (StringsKt.contains$default((CharSequence) str, (CharSequence) SFMiYa.COLON, false, 2, (Object) null)) {
                    List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{SFMiYa.COLON}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() == 2 && !StringsKt.isBlank((CharSequence) listSplit$default.get(0)) && !StringsKt.isBlank((CharSequence) listSplit$default.get(1)) && StringsKt.equals(brand, (String) listSplit$default.get(0), true) && StringsKt.equals(model, (String) listSplit$default.get(1), true)) {
                        zEquals = true;
                    } else {
                        zEquals = false;
                    }
                } else {
                    zEquals = StringsKt.equals(brand, str, true);
                }
                if (zEquals) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean eLbhX59K(FeatureConfig featureConfig) {
        Intrinsics.checkNotNullParameter(featureConfig, "<this>");
        MetaBoolean metaBoolean = featureConfig.getMetaBoolean();
        return !(metaBoolean != null ? Intrinsics.areEqual(metaBoolean.getDisableFoundSweep(), Boolean.TRUE) : false);
    }

    public static final boolean eszJ2B0a(FeatureConfig featureConfig) {
        Intrinsics.checkNotNullParameter(featureConfig, "<this>");
        MetaBoolean metaBoolean = featureConfig.getMetaBoolean();
        return !(metaBoolean != null ? Intrinsics.areEqual(metaBoolean.getDisableAccessibilityManager(), Boolean.TRUE) : false);
    }

    public static final List ivfTYNl(FeatureConfig featureConfig) {
        Intrinsics.checkNotNullParameter(featureConfig, "<this>");
        List installerWhitelist = featureConfig.getInstallerWhitelist();
        if (installerWhitelist != null) {
            if (installerWhitelist.isEmpty()) {
                installerWhitelist = null;
            }
            if (installerWhitelist != null) {
                return installerWhitelist;
            }
        }
        return CollectionsKt.listOf(SFConstants.COM_ANDROID_VENDING);
    }

    public static final boolean osx7Pl0E(FeatureConfig featureConfig) {
        Boolean value;
        Intrinsics.checkNotNullParameter(featureConfig, "<this>");
        MetaBoolean metaBoolean = featureConfig.getMetaBoolean();
        if (metaBoolean == null || (value = metaBoolean.getValue()) == null) {
            return true;
        }
        return value.booleanValue();
    }

    public static final List zDWsfFRp(FeatureConfig featureConfig) {
        Intrinsics.checkNotNullParameter(featureConfig, "<this>");
        List blacklist = featureConfig.getBlacklist();
        return blacklist == null ? CollectionsKt.emptyList() : blacklist;
    }
}
