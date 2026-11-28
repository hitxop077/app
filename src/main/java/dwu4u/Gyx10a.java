package dwu4u;

import android.util.Log;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import net.one97.storefront.modal.sfcommon.Item;
import ui8rywy.ItX6BnZf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class Gyx10a {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final HashMap osx7Pl0E = new HashMap();
    public final String aXYSYCVY;
    public StringBuilder eLbhX59K;
    public final ItX6BnZf eszJ2B0a;
    public int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(ItX6BnZf behavior, String tag, String string) {
            Intrinsics.checkNotNullParameter(behavior, "behavior");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(string, "string");
            eszJ2B0a(behavior, 3, tag, string);
        }

        public final void eLbhX59K(ItX6BnZf behavior, String tag, String format, Object... args) {
            Intrinsics.checkNotNullParameter(behavior, "behavior");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(args, "args");
            if (ui8rywy.O5Z56VT6.gA0EO(behavior)) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
                String str = String.format(format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
                eszJ2B0a(behavior, 3, tag, str);
            }
        }

        public final void eszJ2B0a(ItX6BnZf behavior, int i10, String tag, String string) {
            Intrinsics.checkNotNullParameter(behavior, "behavior");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(string, "string");
            if (ui8rywy.O5Z56VT6.gA0EO(behavior)) {
                String strOsx7Pl0E = osx7Pl0E(string);
                if (!StringsKt.startsWith$default(tag, "FacebookSDK.", false, 2, (Object) null)) {
                    tag = Intrinsics.stringPlus("FacebookSDK.", tag);
                }
                Log.println(i10, tag, strOsx7Pl0E);
                if (behavior == ItX6BnZf.DEVELOPER_ERRORS) {
                    new Exception().printStackTrace();
                }
            }
        }

        public final synchronized void ivfTYNl(String original, String replace) {
            Intrinsics.checkNotNullParameter(original, "original");
            Intrinsics.checkNotNullParameter(replace, "replace");
            Gyx10a.osx7Pl0E.put(original, replace);
        }

        public final synchronized String osx7Pl0E(String str) {
            String strReplace$default;
            strReplace$default = str;
            for (Map.Entry entry : Gyx10a.osx7Pl0E.entrySet()) {
                strReplace$default = StringsKt.replace$default(strReplace$default, (String) entry.getKey(), (String) entry.getValue(), false, 4, (Object) null);
            }
            return strReplace$default;
        }

        public final synchronized void zDWsfFRp(String accessToken) {
            Intrinsics.checkNotNullParameter(accessToken, "accessToken");
            ui8rywy.O5Z56VT6 o5z56vt6 = ui8rywy.O5Z56VT6.eszJ2B0a;
            if (!ui8rywy.O5Z56VT6.gA0EO(ItX6BnZf.INCLUDE_ACCESS_TOKENS)) {
                ivfTYNl(accessToken, "ACCESS_TOKEN_REMOVED");
            }
        }

        public MY3jR() {
        }
    }

    public Gyx10a(ItX6BnZf behavior, String tag) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.zDWsfFRp = 3;
        this.eszJ2B0a = behavior;
        this.aXYSYCVY = Intrinsics.stringPlus("FacebookSDK.", IMpOqqn.oZ7qYn(tag, Item.KEY_TAG));
        this.eLbhX59K = new StringBuilder();
    }

    public final void aXYSYCVY(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        if (dUI84()) {
            this.eLbhX59K.append(string);
        }
    }

    public final boolean dUI84() {
        ui8rywy.O5Z56VT6 o5z56vt6 = ui8rywy.O5Z56VT6.eszJ2B0a;
        return ui8rywy.O5Z56VT6.gA0EO(this.eszJ2B0a);
    }

    public final void eLbhX59K(String format, Object... args) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
        if (dUI84()) {
            StringBuilder sb2 = this.eLbhX59K;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
            String str = String.format(format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
            sb2.append(str);
        }
    }

    public final void ivfTYNl() {
        String string = this.eLbhX59K.toString();
        Intrinsics.checkNotNullExpressionValue(string, "contents.toString()");
        osx7Pl0E(string);
        this.eLbhX59K = new StringBuilder();
    }

    public final void osx7Pl0E(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        ivfTYNl.eszJ2B0a(this.eszJ2B0a, this.zDWsfFRp, this.aXYSYCVY, string);
    }

    public final void zDWsfFRp(String str, Object value) {
        Intrinsics.checkNotNullParameter(str, gVZkz.HmIr);
        Intrinsics.checkNotNullParameter(value, "value");
        eLbhX59K("  %s:\t%s\n", str, value);
    }
}
