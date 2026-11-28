package Mg;

import Jg.UthFilterValue;
import Jg.UthSearchFilterMetaDataModel;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class XbU7b extends JmXmcSi {
    public static final int $stable = 8;
    private final net.one97.paytm.passbook.v2.util.AAnYcst accountFilters;
    private final boolean isDownloadCtaVisible;
    private boolean isRightAnimationVisible;
    private boolean isTransactionVisible;
    private int mFilterSelectedPosition;
    private UthSearchFilterMetaDataModel metaDataModel;
    private final Function1<UthFilterValue, Unit> onQuickFilterClick;
    private JQAVH refreshStripState;
    private boolean showToolTip;
    private String subHeaderText;
    private final boolean uthFilterLogoEnabled;
    private boolean uthSearchBarEnabled;
    private boolean uthSearchBarFilterLogoEnabled;
    private boolean uthSearchLogoEnabled;

    public /* synthetic */ XbU7b(UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel, String str, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10, boolean z15, JQAVH jqavh, boolean z16, boolean z17, net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst, Function1 function1, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : uthSearchFilterMetaDataModel, (i11 & 2) != 0 ? null : str, z10, (i11 & 8) != 0 ? false : z11, (i11 & 16) != 0 ? false : z12, (i11 & 32) != 0 ? false : z13, (i11 & 64) != 0 ? false : z14, i10, (i11 & 256) != 0 ? false : z15, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? JQAVH.IDLE : jqavh, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z16, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z17, (i11 & 4096) != 0 ? null : aAnYcst, (i11 & 8192) != 0 ? null : function1);
    }

    @Override // Mg.JmXmcSi
    public Object clone() {
        return super.clone();
    }

    public final UthSearchFilterMetaDataModel component1() {
        return this.metaDataModel;
    }

    public final JQAVH component10() {
        return this.refreshStripState;
    }

    public final boolean component11() {
        return this.isTransactionVisible;
    }

    public final boolean component12() {
        return this.isDownloadCtaVisible;
    }

    public final net.one97.paytm.passbook.v2.util.AAnYcst component13() {
        return this.accountFilters;
    }

    public final Function1<UthFilterValue, Unit> component14() {
        return this.onQuickFilterClick;
    }

    public final String component2() {
        return this.subHeaderText;
    }

    public final boolean component3() {
        return this.uthFilterLogoEnabled;
    }

    public final boolean component4() {
        return this.uthSearchLogoEnabled;
    }

    public final boolean component5() {
        return this.uthSearchBarEnabled;
    }

    public final boolean component6() {
        return this.uthSearchBarFilterLogoEnabled;
    }

    public final boolean component7() {
        return this.isRightAnimationVisible;
    }

    public final int component8() {
        return this.mFilterSelectedPosition;
    }

    public final boolean component9() {
        return this.showToolTip;
    }

    public final XbU7b copy(UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel, String str, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10, boolean z15, JQAVH refreshStripState, boolean z16, boolean z17, net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst, Function1<? super UthFilterValue, Unit> function1) {
        Intrinsics.checkNotNullParameter(refreshStripState, "refreshStripState");
        return new XbU7b(uthSearchFilterMetaDataModel, str, z10, z11, z12, z13, z14, i10, z15, refreshStripState, z16, z17, aAnYcst, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return Intrinsics.areEqual(this.metaDataModel, xbU7b.metaDataModel) && Intrinsics.areEqual(this.subHeaderText, xbU7b.subHeaderText) && this.uthFilterLogoEnabled == xbU7b.uthFilterLogoEnabled && this.uthSearchLogoEnabled == xbU7b.uthSearchLogoEnabled && this.uthSearchBarEnabled == xbU7b.uthSearchBarEnabled && this.uthSearchBarFilterLogoEnabled == xbU7b.uthSearchBarFilterLogoEnabled && this.isRightAnimationVisible == xbU7b.isRightAnimationVisible && this.mFilterSelectedPosition == xbU7b.mFilterSelectedPosition && this.showToolTip == xbU7b.showToolTip && this.refreshStripState == xbU7b.refreshStripState && this.isTransactionVisible == xbU7b.isTransactionVisible && this.isDownloadCtaVisible == xbU7b.isDownloadCtaVisible && Intrinsics.areEqual(this.accountFilters, xbU7b.accountFilters) && Intrinsics.areEqual(this.onQuickFilterClick, xbU7b.onQuickFilterClick);
    }

    public final net.one97.paytm.passbook.v2.util.AAnYcst getAccountFilters() {
        return this.accountFilters;
    }

    public final int getMFilterSelectedPosition() {
        return this.mFilterSelectedPosition;
    }

    public final UthSearchFilterMetaDataModel getMetaDataModel() {
        return this.metaDataModel;
    }

    public final Function1<UthFilterValue, Unit> getOnQuickFilterClick() {
        return this.onQuickFilterClick;
    }

    public final JQAVH getRefreshStripState() {
        return this.refreshStripState;
    }

    public final boolean getShowToolTip() {
        return this.showToolTip;
    }

    public final String getSubHeaderText() {
        return this.subHeaderText;
    }

    public final boolean getUthFilterLogoEnabled() {
        return this.uthFilterLogoEnabled;
    }

    public final boolean getUthSearchBarEnabled() {
        return this.uthSearchBarEnabled;
    }

    public final boolean getUthSearchBarFilterLogoEnabled() {
        return this.uthSearchBarFilterLogoEnabled;
    }

    public final boolean getUthSearchLogoEnabled() {
        return this.uthSearchLogoEnabled;
    }

    public int hashCode() {
        UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel = this.metaDataModel;
        int iHashCode = (uthSearchFilterMetaDataModel == null ? 0 : uthSearchFilterMetaDataModel.hashCode()) * 31;
        String str = this.subHeaderText;
        int iHashCode2 = (((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.uthFilterLogoEnabled)) * 31) + Boolean.hashCode(this.uthSearchLogoEnabled)) * 31) + Boolean.hashCode(this.uthSearchBarEnabled)) * 31) + Boolean.hashCode(this.uthSearchBarFilterLogoEnabled)) * 31) + Boolean.hashCode(this.isRightAnimationVisible)) * 31) + Integer.hashCode(this.mFilterSelectedPosition)) * 31) + Boolean.hashCode(this.showToolTip)) * 31) + this.refreshStripState.hashCode()) * 31) + Boolean.hashCode(this.isTransactionVisible)) * 31) + Boolean.hashCode(this.isDownloadCtaVisible)) * 31;
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst = this.accountFilters;
        int iHashCode3 = (iHashCode2 + (aAnYcst == null ? 0 : aAnYcst.hashCode())) * 31;
        Function1<UthFilterValue, Unit> function1 = this.onQuickFilterClick;
        return iHashCode3 + (function1 != null ? function1.hashCode() : 0);
    }

    public final boolean isDownloadCtaVisible() {
        return this.isDownloadCtaVisible;
    }

    public final boolean isRightAnimationVisible() {
        return this.isRightAnimationVisible;
    }

    public final boolean isTransactionVisible() {
        return this.isTransactionVisible;
    }

    public final void setMFilterSelectedPosition(int i10) {
        this.mFilterSelectedPosition = i10;
    }

    public final void setMetaDataModel(UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel) {
        this.metaDataModel = uthSearchFilterMetaDataModel;
    }

    public final void setRefreshStripState(JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(jqavh, "<set-?>");
        this.refreshStripState = jqavh;
    }

    public final void setRightAnimationVisible(boolean z10) {
        this.isRightAnimationVisible = z10;
    }

    public final void setShowToolTip(boolean z10) {
        this.showToolTip = z10;
    }

    public final void setSubHeaderText(String str) {
        this.subHeaderText = str;
    }

    public final void setTransactionVisible(boolean z10) {
        this.isTransactionVisible = z10;
    }

    public final void setUthSearchBarEnabled(boolean z10) {
        this.uthSearchBarEnabled = z10;
    }

    public final void setUthSearchBarFilterLogoEnabled(boolean z10) {
        this.uthSearchBarFilterLogoEnabled = z10;
    }

    public final void setUthSearchLogoEnabled(boolean z10) {
        this.uthSearchLogoEnabled = z10;
    }

    public String toString() {
        return "PaymentHistoryRootHeader(metaDataModel=" + this.metaDataModel + ", subHeaderText=" + this.subHeaderText + ", uthFilterLogoEnabled=" + this.uthFilterLogoEnabled + ", uthSearchLogoEnabled=" + this.uthSearchLogoEnabled + ", uthSearchBarEnabled=" + this.uthSearchBarEnabled + ", uthSearchBarFilterLogoEnabled=" + this.uthSearchBarFilterLogoEnabled + ", isRightAnimationVisible=" + this.isRightAnimationVisible + ", mFilterSelectedPosition=" + this.mFilterSelectedPosition + ", showToolTip=" + this.showToolTip + ", refreshStripState=" + this.refreshStripState + ", isTransactionVisible=" + this.isTransactionVisible + ", isDownloadCtaVisible=" + this.isDownloadCtaVisible + ", accountFilters=" + this.accountFilters + ", onQuickFilterClick=" + this.onQuickFilterClick + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public XbU7b(UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel, String str, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10, boolean z15, JQAVH refreshStripState, boolean z16, boolean z17, net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst, Function1<? super UthFilterValue, Unit> function1) {
        Intrinsics.checkNotNullParameter(refreshStripState, "refreshStripState");
        this.metaDataModel = uthSearchFilterMetaDataModel;
        this.subHeaderText = str;
        this.uthFilterLogoEnabled = z10;
        this.uthSearchLogoEnabled = z11;
        this.uthSearchBarEnabled = z12;
        this.uthSearchBarFilterLogoEnabled = z13;
        this.isRightAnimationVisible = z14;
        this.mFilterSelectedPosition = i10;
        this.showToolTip = z15;
        this.refreshStripState = refreshStripState;
        this.isTransactionVisible = z16;
        this.isDownloadCtaVisible = z17;
        this.accountFilters = aAnYcst;
        this.onQuickFilterClick = function1;
    }
}
