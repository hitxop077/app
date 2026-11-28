package yowbxd6;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public static final MY3jR rjljd6i = new MY3jR(null);
    public final int aXYSYCVY;
    public final String dUI84;
    public final int eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final int oZ7qYn;
    public final String osx7Pl0E;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        ID(1),
        TEXT(2),
        TAG(4),
        DESCRIPTION(8),
        HINT(16);

        private final int value;

        AAnYcst(int i10) {
            this.value = i10;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static AAnYcst[] valuesCustom() {
            AAnYcst[] aAnYcstArrValuesCustom = values();
            return (AAnYcst[]) Arrays.copyOf(aAnYcstArrValuesCustom, aAnYcstArrValuesCustom.length);
        }

        public final int getValue() {
            return this.value;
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

    public RFQ3AA8(JSONObject component) throws JSONException {
        Intrinsics.checkNotNullParameter(component, "component");
        String string = component.getString("class_name");
        Intrinsics.checkNotNullExpressionValue(string, "component.getString(PATH_CLASS_NAME_KEY)");
        this.eszJ2B0a = string;
        this.aXYSYCVY = component.optInt("index", -1);
        this.eLbhX59K = component.optInt("id");
        String strOptString = component.optString("text");
        Intrinsics.checkNotNullExpressionValue(strOptString, "component.optString(PATH_TEXT_KEY)");
        this.zDWsfFRp = strOptString;
        String strOptString2 = component.optString(Item.KEY_TAG);
        Intrinsics.checkNotNullExpressionValue(strOptString2, "component.optString(PATH_TAG_KEY)");
        this.ivfTYNl = strOptString2;
        String strOptString3 = component.optString(SFMiYa.UTILITY_KEY_DESCRIPTION);
        Intrinsics.checkNotNullExpressionValue(strOptString3, "component.optString(PATH_DESCRIPTION_KEY)");
        this.osx7Pl0E = strOptString3;
        String strOptString4 = component.optString("hint");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "component.optString(PATH_HINT_KEY)");
        this.dUI84 = strOptString4;
        this.oZ7qYn = component.optInt("match_bitmask");
    }

    public final String aXYSYCVY() {
        return this.osx7Pl0E;
    }

    public final String dUI84() {
        return this.ivfTYNl;
    }

    public final String eLbhX59K() {
        return this.dUI84;
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final int ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final String oZ7qYn() {
        return this.zDWsfFRp;
    }

    public final int osx7Pl0E() {
        return this.oZ7qYn;
    }

    public final int zDWsfFRp() {
        return this.eLbhX59K;
    }
}
