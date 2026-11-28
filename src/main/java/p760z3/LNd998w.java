package p760z3;

import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.paytm.android.pd.tomobilenew.fragments.GU39Hcg;
import com.paytm.android.pd.tomobilenew.reminders.APDReminders;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import p497q7.SFMiYa;
import p524r4.Bv3FS;
import p554s4.AXWzg4r;
import p554s4.O5Z56VT6;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public final String aXYSYCVY(String str, String str2) {
            if (str == null || StringsKt.isBlank(str)) {
                str = null;
            }
            if (str2 == null || StringsKt.isBlank(str2)) {
                str2 = null;
            }
            if (str2 == null || str == null) {
                return str2 == null ? str : str2;
            }
            return str2 + "_" + str;
        }

        public final String ivfTYNl() {
            return RFQ3AA8.eszJ2B0a().aXYSYCVY().nyeBEo();
        }

        public final boolean osx7Pl0E(Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            String strIvfTYNl = ivfTYNl();
            if (strIvfTYNl == null) {
                return false;
            }
            RFQ3AA8.eszJ2B0a().oyaOvpOs().osx7Pl0E(context, zDWsfFRp(str, strIvfTYNl));
            return true;
        }

        public final String zDWsfFRp(String str, String redirectDeeplink) {
            Object objM429constructorimpl;
            Intrinsics.checkNotNullParameter(redirectDeeplink, "redirectDeeplink");
            if (str == null || StringsKt.isBlank(str)) {
                return redirectDeeplink;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                Uri uri = Uri.parse(str);
                Uri uri2 = Uri.parse(redirectDeeplink);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                for (String str2 : queryParameterNames) {
                    String queryParameter = uri.getQueryParameter(str2);
                    if (queryParameter != null) {
                        linkedHashMap.put(str2, queryParameter);
                    }
                }
                Set<String> queryParameterNames2 = uri2.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames2, "getQueryParameterNames(...)");
                for (String str3 : queryParameterNames2) {
                    String queryParameter2 = uri2.getQueryParameter(str3);
                    if (queryParameter2 != null) {
                        linkedHashMap.put(str3, queryParameter2);
                    }
                }
                String strAXYSYCVY = aXYSYCVY(uri.getQueryParameter("source"), uri2.getQueryParameter("source"));
                if (strAXYSYCVY != null) {
                    linkedHashMap.put("source", strAXYSYCVY);
                }
                String strSubstringBefore$default = StringsKt.substringBefore$default(redirectDeeplink, '?', (String) null, 2, (Object) null);
                if (!linkedHashMap.isEmpty()) {
                    Set setEntrySet = linkedHashMap.entrySet();
                    Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                    strSubstringBefore$default = strSubstringBefore$default + "?" + CollectionsKt.joinToString$default(setEntrySet, "&", null, null, 0, null, new Function1() { // from class: z3.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LNd998w.AAnYcst.eLbhX59K((Map.Entry) obj);
                        }
                    }, 30, null);
                }
                objM429constructorimpl = Result.m429constructorimpl(strSubstringBefore$default);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Object obj = redirectDeeplink;
            if (!Result.m435isFailureimpl(objM429constructorimpl)) {
                obj = objM429constructorimpl;
            }
            return (String) obj;
        }

        public static final CharSequence eLbhX59K(Map.Entry entry) {
            Intrinsics.checkNotNullParameter(entry, pJAFbdR.FdxeUUgKacIEnUG);
            return entry.getKey() + SFMiYa.EQUAL_TO + entry.getValue();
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

    public static /* synthetic */ void aXYSYCVY(LNd998w lNd998w, FragmentActivity fragmentActivity, MPCChatChannel mPCChatChannel, String str, String str2, String str3, String str4, Function1 function1, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            str4 = "Chat";
        }
        lNd998w.eszJ2B0a(fragmentActivity, mPCChatChannel, str, str2, str3, str4, function1);
    }

    public final void eLbhX59K(Context context, MPCChatChannel channel, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(source, "source");
        O5Z56VT6 o5z56vt6EszJ2B0a = AXWzg4r.eszJ2B0a(channel);
        if (o5z56vt6EszJ2B0a == null) {
            return;
        }
        zDWsfFRp(context, o5z56vt6EszJ2B0a, source);
    }

    public final void eszJ2B0a(FragmentActivity activity, MPCChatChannel channel, String name, String pulseCategory, String screenName, String longPressSource, Function1 onFavourite) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(pulseCategory, "pulseCategory");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(longPressSource, "longPressSource");
        Intrinsics.checkNotNullParameter(onFavourite, "onFavourite");
        String str = channel.channelUrl;
        GU39Hcg.aXYSYCVY(activity, Bv3FS.MY3jR.Companion.aXYSYCVY(channel, name), pulseCategory, longPressSource, screenName, onFavourite);
    }

    public final void ivfTYNl(Context context, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        APDReminders.INSTANCE.eszJ2B0a(context, new p524r4.O5Z56VT6(source, null, 2, null));
    }

    public final void zDWsfFRp(Context context, O5Z56VT6 searchSelectionType, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchSelectionType, "searchSelectionType");
        Intrinsics.checkNotNullParameter(source, "source");
        Objects.toString(searchSelectionType);
        APDReminders.INSTANCE.eszJ2B0a(context, new p524r4.O5Z56VT6(source, searchSelectionType));
    }
}
