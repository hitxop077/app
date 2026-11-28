package En;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class U080F {
    public static final PropertiesData eszJ2B0a(JmXmcSi jmXmcSi) {
        Intrinsics.checkNotNullParameter(jmXmcSi, "<this>");
        JsonObject propertiesMap = jmXmcSi.getPropertiesMap();
        if (propertiesMap != null) {
            return (PropertiesData) SFMiYa.eszJ2B0a.jAM6dcNA().eLbhX59K(PropertiesData.INSTANCE.serializer(), propertiesMap);
        }
        return null;
    }
}
