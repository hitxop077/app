package com.paytm.sprint.sdk.sdui.actions;

import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.transcation.viewmodel.DirectFormItemType;
import net.one97.storefront.client.menusheet.adapter.SFMenuAdapter;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\u00020\u0001¨\u0006\u0004"}, d2 = {"eventKey", "", "Lcom/paytm/sprint/sdk/sdui/actions/ActionEvent;", "toActionEvent", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ActionKt {
    public static final String eventKey(ActionEvent actionEvent) {
        Intrinsics.checkNotNullParameter(actionEvent, "<this>");
        String lowerCase = actionEvent.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List listSplit$default = StringsKt.split$default((CharSequence) lowerCase, new char[]{'_'}, false, 0, 6, (Object) null);
        return CollectionsKt.first((List<? extends Object>) listSplit$default) + CollectionsKt.joinToString$default(CollectionsKt.drop(listSplit$default, 1), "", null, null, 0, null, new Function1() { // from class: com.paytm.sprint.sdk.sdui.actions.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ActionKt.eventKey$lambda$1((String) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence eventKey$lambda$1(String p10) {
        Intrinsics.checkNotNullParameter(p10, "p");
        if (p10.length() <= 0) {
            return p10;
        }
        StringBuilder sb2 = new StringBuilder();
        String strValueOf = String.valueOf(p10.charAt(0));
        Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        sb2.append((Object) upperCase);
        String strSubstring = p10.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        return sb2.toString();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final ActionEvent toActionEvent(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -2137702827:
                if (!lowerCase.equals("itemclick")) {
                    return null;
                }
                return ActionEvent.ON_ITEM_CLICK;
            case -2078152318:
                if (!lowerCase.equals("lottieloadfailed")) {
                    return null;
                }
                return ActionEvent.ON_LOTTIE_LOAD_FAILED;
            case -1939100487:
                if (!lowerCase.equals("expanded")) {
                    return null;
                }
                return ActionEvent.ON_EXPANDED;
            case -1890998200:
                if (!lowerCase.equals("onlongpress")) {
                    return null;
                }
                return ActionEvent.ON_LONG_PRESS;
            case -1888104084:
                if (!lowerCase.equals("onscroll")) {
                    return null;
                }
                return ActionEvent.ON_SCROLL;
            case -1871959369:
                if (!lowerCase.equals("onsubmit")) {
                    return null;
                }
                return ActionEvent.ON_SUBMIT;
            case -1848728077:
                if (!lowerCase.equals("ontoggle")) {
                    return null;
                }
                return ActionEvent.ON_TOGGLE;
            case -1845251572:
                if (!lowerCase.equals("ontypingstart")) {
                    return null;
                }
                return ActionEvent.ON_TYPING_START;
            case -1603531401:
                if (!lowerCase.equals("onlottiecomplete")) {
                    return null;
                }
                return ActionEvent.ON_LOTTIE_FINISH;
            case -1411068523:
                if (!lowerCase.equals("appear")) {
                    return null;
                }
                return ActionEvent.ON_APPEAR;
            case -1406649863:
                if (!lowerCase.equals("typingstop")) {
                    return null;
                }
                return ActionEvent.ON_TYPING_STOP;
            case -1361636432:
                if (!lowerCase.equals("change")) {
                    return null;
                }
                return ActionEvent.ON_CHANGE;
            case -1322349815:
                if (!lowerCase.equals("onclick")) {
                    return null;
                }
                return ActionEvent.ON_CLICK;
            case -1319495079:
                if (!lowerCase.equals("onfocus")) {
                    return null;
                }
                return ActionEvent.ON_FOCUS;
            case -1308695856:
                if (!lowerCase.equals("onreset")) {
                    return null;
                }
                return ActionEvent.ON_RESET;
            case -1307245381:
                if (!lowerCase.equals("onswipe")) {
                    return null;
                }
                return ActionEvent.ON_SWIPE;
            case -1240199372:
                if (!lowerCase.equals("riveevent")) {
                    return null;
                }
                return ActionEvent.ON_RIVE_EVENT;
            case -1205660971:
                if (!lowerCase.equals("sectionchange")) {
                    return null;
                }
                return ActionEvent.ON_SECTION_CHANGE;
            case -1148008618:
                if (!lowerCase.equals("onsectionchange")) {
                    return null;
                }
                return ActionEvent.ON_SECTION_CHANGE;
            case -1012517178:
                if (!lowerCase.equals("onblur")) {
                    return null;
                }
                return ActionEvent.ON_BLUR;
            case -1012217019:
                if (!lowerCase.equals("onload")) {
                    return null;
                }
                return ActionEvent.ON_LOAD;
            case -987903927:
                if (!lowerCase.equals("riveloadfailed")) {
                    return null;
                }
                return ActionEvent.ON_RIVE_LOAD_FAILED;
            case -907680051:
                if (!lowerCase.equals("scroll")) {
                    return null;
                }
                return ActionEvent.ON_SCROLL;
            case -891535336:
                if (!lowerCase.equals(DirectFormItemType.SUBMIT)) {
                    return null;
                }
                return ActionEvent.ON_SUBMIT;
            case -868304044:
                if (!lowerCase.equals(SFMenuAdapter.ITEM_TYPE_TOGGLE_STRING)) {
                    return null;
                }
                return ActionEvent.ON_TOGGLE;
            case -656486069:
                if (!lowerCase.equals("typingstart")) {
                    return null;
                }
                return ActionEvent.ON_TYPING_START;
            case -593549070:
                if (!lowerCase.equals("lottiefinish")) {
                    return null;
                }
                return ActionEvent.ON_LOTTIE_FINISH;
            case -383565604:
                if (!lowerCase.equals("onrivestatechange")) {
                    return null;
                }
                return ActionEvent.ON_RIVE_STATE_CHANGE;
            case -356765673:
                if (!lowerCase.equals("endreached")) {
                    return null;
                }
                return ActionEvent.ON_END_REACHED;
            case -177721437:
                if (!lowerCase.equals("disappear")) {
                    return null;
                }
                return ActionEvent.ON_DISAPPEAR;
            case -154570920:
                if (!lowerCase.equals("oncollapsed")) {
                    return null;
                }
                return ActionEvent.ON_COLLAPSED;
            case -59523816:
                if (!lowerCase.equals("ontypingstop")) {
                    return null;
                }
                return ActionEvent.ON_TYPING_STOP;
            case 3027047:
                if (!lowerCase.equals("blur")) {
                    return null;
                }
                return ActionEvent.ON_BLUR;
            case 3327206:
                if (!lowerCase.equals("load")) {
                    return null;
                }
                return ActionEvent.ON_LOAD;
            case 47098011:
                if (!lowerCase.equals("rivestatechange")) {
                    return null;
                }
                return ActionEvent.ON_RIVE_STATE_CHANGE;
            case 94750088:
                if (!lowerCase.equals(SFConstants.CLICK)) {
                    return null;
                }
                return ActionEvent.ON_CLICK;
            case 97604824:
                if (!lowerCase.equals("focus")) {
                    return null;
                }
                return ActionEvent.ON_FOCUS;
            case 108404047:
                if (!lowerCase.equals(AddMoneyDeepLinkConstant.FEATURE_TYPE_RESET)) {
                    return null;
                }
                return ActionEvent.ON_RESET;
            case 109854522:
                if (!lowerCase.equals("swipe")) {
                    return null;
                }
                return ActionEvent.ON_SWIPE;
            case 122510166:
                if (!lowerCase.equals("onitemclick")) {
                    return null;
                }
                return ActionEvent.ON_ITEM_CLICK;
            case 143756103:
                if (!lowerCase.equals("longpress")) {
                    return null;
                }
                return ActionEvent.ON_LONG_PRESS;
            case 225411897:
                if (!lowerCase.equals("rivefinish")) {
                    return null;
                }
                return ActionEvent.ON_RIVE_FINISH;
            case 256695322:
                if (!lowerCase.equals("onloadmore")) {
                    return null;
                }
                return ActionEvent.ON_END_REACHED;
            case 441308564:
                if (!lowerCase.equals("itemlongpress")) {
                    return null;
                }
                return ActionEvent.ON_ITEM_LONG_PRESS;
            case 498960917:
                if (!lowerCase.equals("onitemlongpress")) {
                    return null;
                }
                return ActionEvent.ON_ITEM_LONG_PRESS;
            case 766208920:
                if (!lowerCase.equals("onexpanded")) {
                    return null;
                }
                return ActionEvent.ON_EXPANDED;
            case 799319016:
                if (!lowerCase.equals("onriveloadfailed")) {
                    return null;
                }
                return ActionEvent.ON_RIVE_LOAD_FAILED;
            case 904212952:
                if (!lowerCase.equals("lottiecomplete")) {
                    return null;
                }
                return ActionEvent.ON_LOTTIE_FINISH;
            case 990360374:
                if (!lowerCase.equals("onendreached")) {
                    return null;
                }
                return ActionEvent.ON_END_REACHED;
            case 1020013621:
                if (!lowerCase.equals("onriveevent")) {
                    return null;
                }
                return ActionEvent.ON_RIVE_EVENT;
            case 1201891323:
                if (!lowerCase.equals("onlottiefailed")) {
                    return null;
                }
                return ActionEvent.ON_LOTTIE_LOAD_FAILED;
            case 1209426001:
                if (!lowerCase.equals("onlottiefinish")) {
                    return null;
                }
                return ActionEvent.ON_LOTTIE_FINISH;
            case 1284036597:
                if (lowerCase.equals("onvalidate")) {
                    return ActionEvent.ON_VALIDATE;
                }
                return null;
            case 1565003266:
                if (!lowerCase.equals("onrivefailed")) {
                    return null;
                }
                return ActionEvent.ON_RIVE_LOAD_FAILED;
            case 1572537944:
                if (!lowerCase.equals("onrivefinish")) {
                    return null;
                }
                return ActionEvent.ON_RIVE_FINISH;
            case 1751144801:
                if (!lowerCase.equals("onlottieloadfailed")) {
                    return null;
                }
                return ActionEvent.ON_LOTTIE_LOAD_FAILED;
            case 1846353211:
                if (!lowerCase.equals("loadmore")) {
                    return null;
                }
                return ActionEvent.ON_END_REACHED;
            case 1880183383:
                if (!lowerCase.equals("collapsed")) {
                    return null;
                }
                return ActionEvent.ON_COLLAPSED;
            case 1903474740:
                if (!lowerCase.equals("onappear")) {
                    return null;
                }
                return ActionEvent.ON_APPEAR;
            case 1952906831:
                if (!lowerCase.equals("onchange")) {
                    return null;
                }
                return ActionEvent.ON_CHANGE;
            case 2082491556:
                if (!lowerCase.equals("ondisappear")) {
                    return null;
                }
                return ActionEvent.ON_DISAPPEAR;
            default:
                return null;
        }
    }
}
