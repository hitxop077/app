package net.one97.storefront.view.customviews.bonusextension;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001\u001a&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0001\u001a&\u0010\u000b\u001a\u00020\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\f\u001a\u000e\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f\u001a\u0016\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\f\u001a&\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a\u001a\u001e\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001a¨\u0006\u001f"}, d2 = {"coercePositiveInt", "", "raw", "default", "parseBonusExtensionContract", "Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionContract;", "extEnabled", "", "extDaysRaw", "extCountRaw", "extBeforeExpHrsRaw", "resolveExtDetailText", "", "extDetails", "", "grantedCount", "fallback", "extCountKey", "itemTag", "readGrantedCount", "prefJson", "Lorg/json/JSONObject;", "evaluateBonusExtension", "Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionDecision;", "contract", "expiryMillis", "", "serverNowMillis", "resolveExpiryToApplyAtAnimationComplete", "decision", "serverNowMillisAtAnimationComplete", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BonusExtensionDecisionKt {
    public static final int coercePositiveInt(int i10, int i11) {
        return i10 > 0 ? i10 : i11;
    }

    public static final BonusExtensionDecision evaluateBonusExtension(BonusExtensionContract contract, int i10, long j10, long j11) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        if (!contract.getEnabled()) {
            return BonusExtensionDecision.NoExtension.INSTANCE;
        }
        if (i10 >= contract.getExtCount()) {
            return BonusExtensionDecision.NoExtension.INSTANCE;
        }
        long extDays = ((long) contract.getExtDays()) * BonusExtensionDefaults.MILLIS_PER_DAY;
        long extBeforeExpHrs = ((long) contract.getExtBeforeExpHrs()) * BonusExtensionDefaults.MILLIS_PER_HOUR;
        long j12 = j10 - j11;
        if (1 > j12 || j12 > extBeforeExpHrs) {
            return j10 <= j11 ? new BonusExtensionDecision.ExtendFromExpired(j11 + extDays, i10) : BonusExtensionDecision.NoExtension.INSTANCE;
        }
        return new BonusExtensionDecision.ExtendAboutToExpire(j10 + extDays, i10);
    }

    public static final String extCountKey(String itemTag) {
        Intrinsics.checkNotNullParameter(itemTag, "itemTag");
        return itemTag + "_ext_count";
    }

    public static final BonusExtensionContract parseBonusExtensionContract(boolean z10, int i10, int i11, int i12) {
        return new BonusExtensionContract(z10, coercePositiveInt(i10, 7), coercePositiveInt(i11, 7), coercePositiveInt(i12, 24));
    }

    public static final int readGrantedCount(JSONObject prefJson, String itemTag) {
        Intrinsics.checkNotNullParameter(prefJson, "prefJson");
        Intrinsics.checkNotNullParameter(itemTag, "itemTag");
        return RangesKt.coerceAtLeast(prefJson.optInt(extCountKey(itemTag), 0), 0);
    }

    public static final long resolveExpiryToApplyAtAnimationComplete(BonusExtensionDecision decision, BonusExtensionContract contract, long j10) {
        Intrinsics.checkNotNullParameter(decision, "decision");
        Intrinsics.checkNotNullParameter(contract, "contract");
        if (decision instanceof BonusExtensionDecision.ExtendFromExpired) {
            return j10 + (((long) contract.getExtDays()) * BonusExtensionDefaults.MILLIS_PER_DAY);
        }
        if (decision instanceof BonusExtensionDecision.ExtendAboutToExpire) {
            return ((BonusExtensionDecision.ExtendAboutToExpire) decision).getNewExpiryMillis();
        }
        if (!Intrinsics.areEqual(decision, BonusExtensionDecision.NoExtension.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        Long newExpiryMillisOrNull = decision.getNewExpiryMillisOrNull();
        return newExpiryMillisOrNull != null ? newExpiryMillisOrNull.longValue() : j10;
    }

    public static final String resolveExtDetailText(List<String> list, int i10, String fallback) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        if (list != null) {
            listEmptyList = new ArrayList();
            for (Object obj : list) {
                if (!StringsKt.isBlank((String) obj)) {
                    listEmptyList.add(obj);
                }
            }
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (!listEmptyList.isEmpty()) {
            return (String) listEmptyList.get(((i10 % listEmptyList.size()) + listEmptyList.size()) % listEmptyList.size());
        }
        if (StringsKt.isBlank(fallback)) {
            fallback = null;
        }
        return fallback == null ? (String) CollectionsKt.first((List) BonusExtensionDefaults.INSTANCE.getEXT_DETAILS()) : fallback;
    }
}
