package net.one97.storefront.ads.om;

import android.view.View;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.ads.modal.AdsEntity;
import net.one97.storefront.ads.utils.AdsSignalEventLogger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nHÂ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\fHÂ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u001c\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJT\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u001b\"\u0004\b-\u0010.R.\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010/\u001a\u0004\b0\u0010\u001d\"\u0004\b1\u00102R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u00103\u001a\u0004\b4\u0010\u001f\"\u0004\b5\u00106R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u00107R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00108R\u0013\u0010:\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b9\u0010\u0017R\u0013\u0010<\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b;\u0010\u0019¨\u0006="}, d2 = {"Lnet/one97/storefront/ads/om/OmModel;", "", "Lnet/one97/storefront/ads/modal/AdsEntity;", "adsEntity", "", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "obstructions", "LC1/AAnYcst;", "adSession", "LC1/MY3jR;", "_adEvents", "Lcom/iab/omid/library/paytm/adsession/media/AAnYcst;", "_mediaEvents", "<init>", "(Lnet/one97/storefront/ads/modal/AdsEntity;Ljava/util/List;LC1/AAnYcst;LC1/MY3jR;Lcom/iab/omid/library/paytm/adsession/media/AAnYcst;)V", "sfAdEntity", "", "eventLabel2", "", "handleExceptionCase", "(Lnet/one97/storefront/ads/modal/AdsEntity;LC1/AAnYcst;Ljava/lang/String;)V", "component4", "()LC1/MY3jR;", "component5", "()Lcom/iab/omid/library/paytm/adsession/media/AAnYcst;", "component1", "()Lnet/one97/storefront/ads/modal/AdsEntity;", "component2", "()Ljava/util/List;", "component3", "()LC1/AAnYcst;", "copy", "(Lnet/one97/storefront/ads/modal/AdsEntity;Ljava/util/List;LC1/AAnYcst;LC1/MY3jR;Lcom/iab/omid/library/paytm/adsession/media/AAnYcst;)Lnet/one97/storefront/ads/om/OmModel;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lnet/one97/storefront/ads/modal/AdsEntity;", "getAdsEntity", "setAdsEntity", "(Lnet/one97/storefront/ads/modal/AdsEntity;)V", "Ljava/util/List;", "getObstructions", "setObstructions", "(Ljava/util/List;)V", "LC1/AAnYcst;", "getAdSession", "setAdSession", "(LC1/AAnYcst;)V", "LC1/MY3jR;", "Lcom/iab/omid/library/paytm/adsession/media/AAnYcst;", "getAdEvents", "adEvents", "getMediaEvents", "mediaEvents", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OmModel {
    public static final int $stable = 8;
    private C1.MY3jR _adEvents;
    private com.iab.omid.library.paytm.adsession.media.AAnYcst _mediaEvents;
    private C1.AAnYcst adSession;
    private AdsEntity adsEntity;
    private List<WeakReference<View>> obstructions;

    public OmModel(AdsEntity adsEntity, List<WeakReference<View>> obstructions, C1.AAnYcst aAnYcst, C1.MY3jR mY3jR, com.iab.omid.library.paytm.adsession.media.AAnYcst aAnYcst2) {
        Intrinsics.checkNotNullParameter(adsEntity, "adsEntity");
        Intrinsics.checkNotNullParameter(obstructions, "obstructions");
        this.adsEntity = adsEntity;
        this.obstructions = obstructions;
        this.adSession = aAnYcst;
        this._adEvents = mY3jR;
        this._mediaEvents = aAnYcst2;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final C1.MY3jR get_adEvents() {
        return this._adEvents;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final com.iab.omid.library.paytm.adsession.media.AAnYcst get_mediaEvents() {
        return this._mediaEvents;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OmModel copy$default(OmModel omModel, AdsEntity adsEntity, List list, C1.AAnYcst aAnYcst, C1.MY3jR mY3jR, com.iab.omid.library.paytm.adsession.media.AAnYcst aAnYcst2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            adsEntity = omModel.adsEntity;
        }
        if ((i10 & 2) != 0) {
            list = omModel.obstructions;
        }
        if ((i10 & 4) != 0) {
            aAnYcst = omModel.adSession;
        }
        if ((i10 & 8) != 0) {
            mY3jR = omModel._adEvents;
        }
        if ((i10 & 16) != 0) {
            aAnYcst2 = omModel._mediaEvents;
        }
        com.iab.omid.library.paytm.adsession.media.AAnYcst aAnYcst3 = aAnYcst2;
        C1.AAnYcst aAnYcst4 = aAnYcst;
        return omModel.copy(adsEntity, list, aAnYcst4, mY3jR, aAnYcst3);
    }

    private final void handleExceptionCase(AdsEntity sfAdEntity, C1.AAnYcst adSession, String eventLabel2) {
        AdsSignalEventLogger.Companion.fireSignalEvents$default(AdsSignalEventLogger.INSTANCE, sfAdEntity, adSession, AdsSignalEventLogger.OM_SESSION_ERROR, eventLabel2, null, 16, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AdsEntity getAdsEntity() {
        return this.adsEntity;
    }

    public final List<WeakReference<View>> component2() {
        return this.obstructions;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final C1.AAnYcst getAdSession() {
        return this.adSession;
    }

    public final OmModel copy(AdsEntity adsEntity, List<WeakReference<View>> obstructions, C1.AAnYcst adSession, C1.MY3jR _adEvents, com.iab.omid.library.paytm.adsession.media.AAnYcst _mediaEvents) {
        Intrinsics.checkNotNullParameter(adsEntity, "adsEntity");
        Intrinsics.checkNotNullParameter(obstructions, "obstructions");
        return new OmModel(adsEntity, obstructions, adSession, _adEvents, _mediaEvents);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OmModel)) {
            return false;
        }
        OmModel omModel = (OmModel) other;
        return Intrinsics.areEqual(this.adsEntity, omModel.adsEntity) && Intrinsics.areEqual(this.obstructions, omModel.obstructions) && Intrinsics.areEqual(this.adSession, omModel.adSession) && Intrinsics.areEqual(this._adEvents, omModel._adEvents) && Intrinsics.areEqual(this._mediaEvents, omModel._mediaEvents);
    }

    public final C1.MY3jR getAdEvents() {
        C1.AAnYcst aAnYcst;
        if (this._adEvents == null && (aAnYcst = this.adSession) != null) {
            try {
                this._adEvents = C1.MY3jR.eszJ2B0a(aAnYcst);
                OmManager.Companion.getTAG();
            } catch (Exception e10) {
                OmManager.Companion.getTAG();
                e10.getMessage();
                handleExceptionCase(this.adsEntity, this.adSession, AdsSignalEventLogger.OM_AD_EVENT_CREATION_FAILED);
            }
        }
        return this._adEvents;
    }

    public final C1.AAnYcst getAdSession() {
        return this.adSession;
    }

    public final AdsEntity getAdsEntity() {
        return this.adsEntity;
    }

    public final com.iab.omid.library.paytm.adsession.media.AAnYcst getMediaEvents() {
        C1.AAnYcst aAnYcst;
        if (this._mediaEvents == null && (aAnYcst = this.adSession) != null) {
            try {
                this._mediaEvents = com.iab.omid.library.paytm.adsession.media.AAnYcst.dUI84(aAnYcst);
                OmManager.Companion.getTAG();
            } catch (Exception e10) {
                OmManager.Companion.getTAG();
                e10.getMessage();
                handleExceptionCase(this.adsEntity, this.adSession, AdsSignalEventLogger.OM_MEDIA_EVENT_CREATION_FAILED);
            }
        }
        return this._mediaEvents;
    }

    public final List<WeakReference<View>> getObstructions() {
        return this.obstructions;
    }

    public int hashCode() {
        int iHashCode = ((this.adsEntity.hashCode() * 31) + this.obstructions.hashCode()) * 31;
        C1.AAnYcst aAnYcst = this.adSession;
        int iHashCode2 = (iHashCode + (aAnYcst == null ? 0 : aAnYcst.hashCode())) * 31;
        C1.MY3jR mY3jR = this._adEvents;
        int iHashCode3 = (iHashCode2 + (mY3jR == null ? 0 : mY3jR.hashCode())) * 31;
        com.iab.omid.library.paytm.adsession.media.AAnYcst aAnYcst2 = this._mediaEvents;
        return iHashCode3 + (aAnYcst2 != null ? aAnYcst2.hashCode() : 0);
    }

    public final void setAdSession(C1.AAnYcst aAnYcst) {
        this.adSession = aAnYcst;
    }

    public final void setAdsEntity(AdsEntity adsEntity) {
        Intrinsics.checkNotNullParameter(adsEntity, "<set-?>");
        this.adsEntity = adsEntity;
    }

    public final void setObstructions(List<WeakReference<View>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.obstructions = list;
    }

    public String toString() {
        return "OmModel(adsEntity=" + this.adsEntity + ", obstructions=" + this.obstructions + ", adSession=" + this.adSession + ", _adEvents=" + this._adEvents + ", _mediaEvents=" + this._mediaEvents + ")";
    }

    public /* synthetic */ OmModel(AdsEntity adsEntity, List list, C1.AAnYcst aAnYcst, C1.MY3jR mY3jR, com.iab.omid.library.paytm.adsession.media.AAnYcst aAnYcst2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(adsEntity, list, aAnYcst, (i10 & 8) != 0 ? null : mY3jR, (i10 & 16) != 0 ? null : aAnYcst2);
    }
}
