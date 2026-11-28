package net.one97.paytm.smssdk.fraud.utils;

import Ac.HicDZW;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import ku.XbU7b;
import p482pn.MaskRegex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class RFQ3AA8 {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final CharSequence zDWsfFRp(MaskRegex maskRegex, MatchResult matchResult) {
            Intrinsics.checkNotNullParameter(matchResult, "matchResult");
            String value = matchResult.getValue();
            int length = (int) (((double) value.length()) * (((double) maskRegex.getBodyMaskPercent()) / ((double) 100)));
            String strRepeat = StringsKt.repeat(XbU7b.ANY_MARKER, length);
            String strSubstring = value.substring(length);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strRepeat + strSubstring;
        }

        public final long aXYSYCVY() {
            HashMap mapQLLw0g = net.one97.paytm.smssdk.fraud.work.AAnYcst.eszJ2B0a.oZ7qYn().qLLw0g();
            Objects.toString(mapQLLw0g);
            try {
                String str = (String) mapQLLw0g.get("BR_execution_limit");
                if (str != null) {
                    return Long.parseLong(str);
                }
                return 9000L;
            } catch (NumberFormatException e10) {
                e10.getMessage();
                return 9000L;
            }
        }

        public final String eLbhX59K(String smsBody, final MaskRegex maskRegex) {
            Intrinsics.checkNotNullParameter(smsBody, "smsBody");
            Intrinsics.checkNotNullParameter(maskRegex, "maskRegex");
            Regex regex = new Regex(maskRegex.getBodyMaskRegex());
            maskRegex.getBodyMaskPercent();
            maskRegex.getBodyMaskRegex();
            return regex.replace(smsBody, new Function1() { // from class: net.one97.paytm.smssdk.fraud.utils.AAnYcst
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RFQ3AA8.MY3jR.zDWsfFRp(maskRegex, (MatchResult) obj);
                }
            });
        }

        public final int ivfTYNl(String key, int i10, HashMap fraudSmsConfig) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(fraudSmsConfig, "fraudSmsConfig");
            try {
                String str = (String) fraudSmsConfig.get(key);
                if (str != null) {
                    return Integer.parseInt(str);
                }
            } catch (NumberFormatException e10) {
                e10.getMessage();
                HicDZW.zDWsfFRp(e10);
            }
            return i10;
        }

        public final long osx7Pl0E(String key, long j10, HashMap fraudSmsConfig) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(fraudSmsConfig, "fraudSmsConfig");
            try {
                String str = (String) fraudSmsConfig.get(key);
                if (str != null) {
                    return Long.parseLong(str);
                }
            } catch (NumberFormatException e10) {
                e10.getMessage();
                HicDZW.zDWsfFRp(e10);
            }
            return j10;
        }

        public MY3jR() {
        }
    }
}
