package Z9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import klo.yui.bnm.NativeInteractor;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractorContract;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Params;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MwFCYRl {
    public static MwFCYRl eLbhX59K;
    public AppProtecttInteractorContract.SdkCallBacks eszJ2B0a;
    public static final HashMap aXYSYCVY = new HashMap();
    public static final kotlinx.coroutines.QLaNltKD zDWsfFRp = kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY().plus(kotlinx.coroutines.S104V.aXYSYCVY(null, 1, null)));
    public static final p349lb.MY3jR ivfTYNl = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);

    public static List aXYSYCVY(List ruleList) {
        Object next;
        ArrayList arrayList;
        List<Params> addparmsList;
        Intrinsics.checkNotNullParameter(ruleList, "ruleList");
        if (!N5ObrQe.ewJcJR) {
            return CollectionsKt.toMutableList((Collection) ruleList);
        }
        zu.D4KLUvX d4KLUvX = N5ObrQe.fih7CMk;
        HashMap response = d4KLUvX != null ? d4KLUvX.eszJ2B0a() : null;
        Intrinsics.checkNotNull(response);
        try {
            Iterator it2 = ruleList.iterator();
            while (it2.hasNext()) {
                Rule rule = (Rule) it2.next();
                if (rule.getIsDeleted() == null) {
                    response.put(Integer.valueOf(rule.getRuleid()), rule);
                } else {
                    String isDeleted = rule.getIsDeleted();
                    Intrinsics.checkNotNull(isDeleted);
                    if (StringsKt.contains$default((CharSequence) isDeleted, (CharSequence) SDKConstants.FALSE, false, 2, (Object) null)) {
                        response.put(Integer.valueOf(rule.getRuleid()), rule);
                    } else if (response.containsKey(Integer.valueOf(rule.getRuleid()))) {
                        response.remove(Integer.valueOf(rule.getRuleid()));
                    }
                }
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.printException(e10);
        }
        try {
            Iterator it3 = ruleList.iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (((Rule) next).getRuleid() != 1059);
            Rule rule2 = (Rule) next;
            if (rule2 == null || (addparmsList = rule2.getAddparmsList()) == null) {
                arrayList = null;
            } else {
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(addparmsList, 10));
                Iterator<T> it4 = addparmsList.iterator();
                while (it4.hasNext()) {
                    arrayList2.add(((Params) it4.next()).getAddpar1());
                }
                arrayList = arrayList2;
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                String pubKey = CollectionsKt.joinToString$default(arrayList, "|", null, null, 0, null, null, 62, null);
                Intrinsics.checkNotNullParameter(pubKey, "pubKey");
                vu.U080F.uTIfLNK0(pubKey, "app_protectt_trik_key");
            }
        } catch (Exception e11) {
            LogUtil logUtil = LogUtil.INSTANCE;
            e11.toString();
            logUtil.getClass();
        }
        if (N5ObrQe.fih7CMk != null) {
            Intrinsics.checkNotNullParameter(response, "response");
            HashMap map = vu.MY3jR.eszJ2B0a;
            Intrinsics.checkNotNullParameter(response, "response");
            vu.MY3jR.eszJ2B0a = response;
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new vu.Bv3FS(response, null), 2, null);
        }
        Collection collectionValues = response.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt.toMutableList(collectionValues);
    }

    public static Rule eszJ2B0a(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        Rule rule2 = new Rule();
        rule2.setRuleid(rule.getRuleid());
        rule2.setRuleaction(rule.getRuleaction());
        rule2.setMdyDate(rule.getMdyDate());
        rule2.setPostStatus(rule.getPostStatus());
        String result = rule.getResult();
        if (result == null || result.length() == 0) {
            rule2.setResult(rule.getResult());
        } else {
            rule2.setResult(rule.getResult() + "@@" + Ncz6mJ.m7KrVcu());
        }
        rule2.setMobileSessionID(rule.getMobileSessionID());
        rule2.setThreatDetectedFlag(rule.getThreatDetectedFlag());
        rule2.setThreatDateAndTime(rule.getThreatDateAndTime());
        return rule2;
    }

    public static Response zDWsfFRp(Rule rule) {
        if (tf9n8a5.KPH7ZX6.yxejkub.contains(Integer.valueOf(rule.getRuleid()))) {
            Integer numValueOf = Integer.valueOf(rule.getRuleid());
            String title = rule.getTitle();
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            return new Response(numValueOf, title, Ncz6mJ.bJd1xA(NVYHbAY.yDLVZ(), NativeInteractor.INSTANCE.str9()), rule.getMsg(), rule.getRuleaction(), rule.getResult(), rule.getClearDataFlag(), rule.getRuleMessage());
        }
        Integer numValueOf2 = Integer.valueOf(rule.getRuleid());
        String title2 = rule.getTitle();
        Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
        NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
        return new Response(numValueOf2, title2, Ncz6mJ.bJd1xA(NVYHbAY.yDLVZ(), NativeInteractor.INSTANCE.str9()), rule.getMsg(), rule.getRuleaction(), rule.getClearDataFlag(), rule.getRuleMessage());
    }

    public final synchronized void eLbhX59K(Rule data) {
        Intrinsics.checkNotNullParameter(data, "data");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(zDWsfFRp, null, null, new ER8B1J(data, this, null), 3, null);
        if (!N5ObrQe.ewJcJR) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new AliKj1I(data, this, null), 2, null);
            return;
        }
        kotlinx.coroutines.OhhnIqrf ohhnIqrf = kotlinx.coroutines.OhhnIqrf.njNibPNp;
        kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new FsJiNjAN(data, this, null), 2, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new AAnYcst(data, this, null), 2, null);
    }
}
