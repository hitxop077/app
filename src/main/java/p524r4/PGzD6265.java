package p524r4;

import android.net.Uri;
import com.paytm.android.pd.tobank.states.ComposeList;
import com.paytm.android.pd.tomobile.W7Cnq5;
import com.paytm.network.utils.RedirectTrail;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.CWlPQz9u;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class PGzD6265 implements JmXmcSi {
    public final CWlPQz9u aXYSYCVY;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;
    public final Function0 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        OPTED_REMINDER,
        SUGGESTED_REMINDER,
        ANALYTICS,
        NOT_A_REMINDER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements IJRDataModel {
        public static final int $stable = 0;
        private final String avatarUrl;
        private final boolean canShowInwardTxnIcon;
        private final String combinedRuleIds;
        private final String customType;
        private final String deeplink;
        private final String experimentId;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final String f4157id;
        private final String initial;
        private final boolean isFav;
        private final String name;
        private final String ruleId;
        private final AAnYcst suggestionType;

        public MY3jR(String id2, String ruleId, String experimentId, String str, String name, String str2, boolean z10, boolean z11, String deeplink, String combinedRuleIds, AAnYcst suggestionType) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(ruleId, "ruleId");
            Intrinsics.checkNotNullParameter(experimentId, "experimentId");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            Intrinsics.checkNotNullParameter(combinedRuleIds, "combinedRuleIds");
            Intrinsics.checkNotNullParameter(suggestionType, "suggestionType");
            this.f4157id = id2;
            this.ruleId = ruleId;
            this.experimentId = experimentId;
            this.customType = str;
            this.name = name;
            this.avatarUrl = str2;
            this.isFav = z10;
            this.canShowInwardTxnIcon = z11;
            this.deeplink = deeplink;
            this.combinedRuleIds = combinedRuleIds;
            this.suggestionType = suggestionType;
            this.initial = W7Cnq5.zPJpxWz(name);
        }

        public static /* synthetic */ MY3jR copy$default(MY3jR mY3jR, String str, String str2, String str3, String str4, String str5, String str6, boolean z10, boolean z11, String str7, String str8, AAnYcst aAnYcst, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = mY3jR.f4157id;
            }
            if ((i10 & 2) != 0) {
                str2 = mY3jR.ruleId;
            }
            if ((i10 & 4) != 0) {
                str3 = mY3jR.experimentId;
            }
            if ((i10 & 8) != 0) {
                str4 = mY3jR.customType;
            }
            if ((i10 & 16) != 0) {
                str5 = mY3jR.name;
            }
            if ((i10 & 32) != 0) {
                str6 = mY3jR.avatarUrl;
            }
            if ((i10 & 64) != 0) {
                z10 = mY3jR.isFav;
            }
            if ((i10 & 128) != 0) {
                z11 = mY3jR.canShowInwardTxnIcon;
            }
            if ((i10 & 256) != 0) {
                str7 = mY3jR.deeplink;
            }
            if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                str8 = mY3jR.combinedRuleIds;
            }
            if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                aAnYcst = mY3jR.suggestionType;
            }
            String str9 = str8;
            AAnYcst aAnYcst2 = aAnYcst;
            boolean z12 = z11;
            String str10 = str7;
            String str11 = str6;
            boolean z13 = z10;
            String str12 = str5;
            String str13 = str3;
            return mY3jR.copy(str, str2, str13, str4, str12, str11, z13, z12, str10, str9, aAnYcst2);
        }

        public final String component1() {
            return this.f4157id;
        }

        public final String component10() {
            return this.combinedRuleIds;
        }

        public final AAnYcst component11() {
            return this.suggestionType;
        }

        public final String component2() {
            return this.ruleId;
        }

        public final String component3() {
            return this.experimentId;
        }

        public final String component4() {
            return this.customType;
        }

        public final String component5() {
            return this.name;
        }

        public final String component6() {
            return this.avatarUrl;
        }

        public final boolean component7() {
            return this.isFav;
        }

        public final boolean component8() {
            return this.canShowInwardTxnIcon;
        }

        public final String component9() {
            return this.deeplink;
        }

        public final MY3jR copy(String id2, String ruleId, String experimentId, String str, String name, String str2, boolean z10, boolean z11, String deeplink, String combinedRuleIds, AAnYcst suggestionType) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(ruleId, "ruleId");
            Intrinsics.checkNotNullParameter(experimentId, "experimentId");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            Intrinsics.checkNotNullParameter(combinedRuleIds, "combinedRuleIds");
            Intrinsics.checkNotNullParameter(suggestionType, "suggestionType");
            return new MY3jR(id2, ruleId, experimentId, str, name, str2, z10, z11, deeplink, combinedRuleIds, suggestionType);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.f4157id, mY3jR.f4157id) && Intrinsics.areEqual(this.ruleId, mY3jR.ruleId) && Intrinsics.areEqual(this.experimentId, mY3jR.experimentId) && Intrinsics.areEqual(this.customType, mY3jR.customType) && Intrinsics.areEqual(this.name, mY3jR.name) && Intrinsics.areEqual(this.avatarUrl, mY3jR.avatarUrl) && this.isFav == mY3jR.isFav && this.canShowInwardTxnIcon == mY3jR.canShowInwardTxnIcon && Intrinsics.areEqual(this.deeplink, mY3jR.deeplink) && Intrinsics.areEqual(this.combinedRuleIds, mY3jR.combinedRuleIds) && this.suggestionType == mY3jR.suggestionType;
        }

        public final String getAvatarUrl() {
            return this.avatarUrl;
        }

        public final boolean getCanShowInwardTxnIcon() {
            return this.canShowInwardTxnIcon;
        }

        public final String getCombinedRuleIds() {
            return this.combinedRuleIds;
        }

        public final String getCustomType() {
            return this.customType;
        }

        public final String getDeeplink() {
            return this.deeplink;
        }

        public final String getExperimentId() {
            return this.experimentId;
        }

        public final String getId() {
            return this.f4157id;
        }

        public final String getInitial() {
            return this.initial;
        }

        public final String getName() {
            return this.name;
        }

        public final String getRuleId() {
            return this.ruleId;
        }

        public final AAnYcst getSuggestionType() {
            return this.suggestionType;
        }

        public final String getUserTypeFromDeeplink() {
            try {
                return Uri.parse(this.deeplink).getQueryParameter("userType");
            } catch (Exception e10) {
                e10.getMessage();
                return null;
            }
        }

        public int hashCode() {
            int iHashCode = ((((this.f4157id.hashCode() * 31) + this.ruleId.hashCode()) * 31) + this.experimentId.hashCode()) * 31;
            String str = this.customType;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.name.hashCode()) * 31;
            String str2 = this.avatarUrl;
            return ((((((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isFav)) * 31) + Boolean.hashCode(this.canShowInwardTxnIcon)) * 31) + this.deeplink.hashCode()) * 31) + this.combinedRuleIds.hashCode()) * 31) + this.suggestionType.hashCode();
        }

        public final boolean isFav() {
            return this.isFav;
        }

        public String toString() {
            return "Suggestion(id=" + this.f4157id + ", ruleId=" + this.ruleId + ", experimentId=" + this.experimentId + ", customType=" + this.customType + ", name=" + this.name + ", avatarUrl=" + this.avatarUrl + ", isFav=" + this.isFav + ", canShowInwardTxnIcon=" + this.canShowInwardTxnIcon + ", deeplink=" + this.deeplink + ", combinedRuleIds=" + this.combinedRuleIds + ", suggestionType=" + this.suggestionType + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public static final MY3jR zDWsfFRp = new MY3jR(null);
        public final int aXYSYCVY;
        public final ComposeList eLbhX59K;
        public final boolean eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final RFQ3AA8 eszJ2B0a() {
                return new RFQ3AA8(false, 8, com.paytm.android.pd.tobank.states.AAnYcst.eszJ2B0a(new MY3jR[0]));
            }

            public MY3jR() {
            }
        }

        public RFQ3AA8(boolean z10, int i10, ComposeList items) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.eszJ2B0a = z10;
            this.aXYSYCVY = i10;
            this.eLbhX59K = items;
        }

        public static /* synthetic */ RFQ3AA8 aXYSYCVY(RFQ3AA8 rfq3aa8, boolean z10, int i10, ComposeList composeList, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                z10 = rfq3aa8.eszJ2B0a;
            }
            if ((i11 & 2) != 0) {
                i10 = rfq3aa8.aXYSYCVY;
            }
            if ((i11 & 4) != 0) {
                composeList = rfq3aa8.eLbhX59K;
            }
            return rfq3aa8.eszJ2B0a(z10, i10, composeList);
        }

        public final ComposeList eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return this.eszJ2B0a == rfq3aa8.eszJ2B0a && this.aXYSYCVY == rfq3aa8.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K);
        }

        public final RFQ3AA8 eszJ2B0a(boolean z10, int i10, ComposeList items) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new RFQ3AA8(z10, i10, items);
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode();
        }

        public final boolean ivfTYNl() {
            return this.eszJ2B0a;
        }

        public String toString() {
            return "SuggestionState(isLoading=" + this.eszJ2B0a + ", limit=" + this.aXYSYCVY + ", items=" + this.eLbhX59K + ")";
        }

        public final int zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    public PGzD6265(String title, CWlPQz9u state, boolean z10, Function0 onFirstRender) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onFirstRender, "onFirstRender");
        this.eszJ2B0a = title;
        this.aXYSYCVY = state;
        this.eLbhX59K = z10;
        this.zDWsfFRp = onFirstRender;
    }

    public static /* synthetic */ PGzD6265 aXYSYCVY(PGzD6265 pGzD6265, String str, CWlPQz9u cWlPQz9u, boolean z10, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = pGzD6265.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            cWlPQz9u = pGzD6265.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            z10 = pGzD6265.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            function0 = pGzD6265.zDWsfFRp;
        }
        return pGzD6265.eszJ2B0a(str, cWlPQz9u, z10, function0);
    }

    public final Function0 eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PGzD6265)) {
            return false;
        }
        PGzD6265 pGzD6265 = (PGzD6265) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, pGzD6265.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, pGzD6265.aXYSYCVY) && this.eLbhX59K == pGzD6265.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, pGzD6265.zDWsfFRp);
    }

    public final PGzD6265 eszJ2B0a(String title, CWlPQz9u state, boolean z10, Function0 onFirstRender) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onFirstRender, "onFirstRender");
        return new PGzD6265(title, state, z10, onFirstRender);
    }

    public int hashCode() {
        return (((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode();
    }

    public final String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final boolean osx7Pl0E() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "SuggestionSection(title=" + this.eszJ2B0a + ", state=" + this.aXYSYCVY + ", isLongPressEnabled=" + this.eLbhX59K + ", onFirstRender=" + this.zDWsfFRp + ")";
    }

    public final CWlPQz9u zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
