package net.one97.paytm.v2.features.offerdetail.viewmodel;

import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.vipcashback.CashBackBaseMyOfferModalV4;
import net.one97.paytm.common.entity.vipcashback.CashBackBaseNewOfferDetailV4;
import net.one97.paytm.common.entity.vipcashback.CashBackBaseTNCModal;
import net.one97.paytm.common.entity.vipcashback.CashBackGameDetailV4;
import net.one97.paytm.common.entity.vipcashback.GameOfferDetailModel;
import net.one97.paytm.common.entity.vipcashback.TransactionsInfo;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.vipcashback.helper.XbU7b;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import p411nc.Jg4Z0Io9;
import p411nc.Lx1jI;
import p411nc.NUIvmoc;
import p411nc.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b(\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\fJ\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020(¢\u0006\u0004\b)\u0010*J\u001d\u0010,\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\b¢\u0006\u0004\b,\u0010-J5\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u0001022\u0006\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020\b2\u0006\u00101\u001a\u00020\b¢\u0006\u0004\b4\u00105R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001c\u0010A\u001a\b\u0012\u0004\u0012\u00020>0\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001c\u0010D\u001a\b\u0012\u0004\u0012\u00020B0\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010@R(\u0010I\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010@\u001a\u0004\bF\u0010\u0007\"\u0004\bG\u0010HR(\u0010M\u001a\b\u0012\u0004\u0012\u00020#0\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010@\u001a\u0004\bK\u0010\u0007\"\u0004\bL\u0010HR(\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00170\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010@\u001a\u0004\bO\u0010\u0007\"\u0004\bP\u0010HR(\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00170\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010@\u001a\u0004\bS\u0010\u0007\"\u0004\bT\u0010HR(\u0010X\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010@\u001a\u0004\bV\u0010\u0007\"\u0004\bW\u0010HR$\u0010^\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010\u0014R$\u0010c\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bT\u0010\u0011R\u001c\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010@R\u0017\u0010g\u001a\b\u0012\u0004\u0012\u00020B0\u001f8F¢\u0006\u0006\u001a\u0004\bf\u0010\"R\u0017\u0010i\u001a\b\u0012\u0004\u0012\u00020>0\u001f8F¢\u0006\u0006\u001a\u0004\bh\u0010\"¨\u0006j"}, d2 = {"Lnet/one97/paytm/v2/features/offerdetail/viewmodel/GameCampainViewModel;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "Landroidx/lifecycle/AfGFIA;", "Lnc/MY3jR;", "vZ7b2", "()Landroidx/lifecycle/AfGFIA;", "", "gameCampaignId", "", "n40GqHTQ", "(Ljava/lang/String;)V", "gameId", "vY04b", "data", "lLajV96G", "(Lnc/MY3jR;)V", "Lnc/Jg4Z0Io9;", "lAA5v0F", "(Lnc/Jg4Z0Io9;)V", "tncUrl", "t6NhO2", "", "offerAccepted", "wsnPLH", "(Z)V", "Lnet/one97/paytm/common/entity/vipcashback/CashBackBaseMyOfferModalV4;", "response", "mO2eijT", "(Lnet/one97/paytm/common/entity/vipcashback/CashBackBaseMyOfferModalV4;)Ljava/lang/String;", "Landroidx/lifecycle/ZKBAd;", "", "ueK9oLv", "()Landroidx/lifecycle/ZKBAd;", "Lnet/one97/paytm/common/entity/vipcashback/GameOfferDetailModel;", "fxjjp3L", "(Lnc/MY3jR;)Lnet/one97/paytm/common/entity/vipcashback/GameOfferDetailModel;", "kHUok5hr", "(Lnc/Jg4Z0Io9;)Lnet/one97/paytm/common/entity/vipcashback/GameOfferDetailModel;", "Lnet/one97/paytm/common/entity/vipcashback/CashBackBaseNewOfferDetailV4;", "zY0gbzI", "(Lnet/one97/paytm/common/entity/vipcashback/CashBackBaseNewOfferDetailV4;)V", "campaignId", "mdZSo", "(ZLjava/lang/String;)V", "gameGameOfferDetailModel", "paymentDoneString", "timelineToText", "timelineDoneText", "", "Lnet/one97/paytm/common/entity/vipcashback/TransactionsInfo;", "lRish", "(Lnet/one97/paytm/common/entity/vipcashback/GameOfferDetailModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "LDp/AAnYcst;", "njNibPNp", "LDp/AAnYcst;", "hk3cm", "()LDp/AAnYcst;", "setRepository", "(LDp/AAnYcst;)V", "repository", "Lcom/paytm/network/model/NetworkCustomError;", "vo5p9AUA", "Landroidx/lifecycle/AfGFIA;", "_showError", "Lcom/paytm/network/CJRCommonNetworkCall;", "gmzPK", "_showNetworkError", "zYD7SXW6", "pRC4y", "xaBTL6e", "(Landroidx/lifecycle/AfGFIA;)V", "activateOfferDetailModel", "xINpNt2d", "i8UtiT", "setGameOfferDetail", "gameOfferDetail", "fdmP9GD", "znIff", "set_nodata", "_nodata", "vskcqLTQ", "isCampaignData", "setCampaignData", "pz7TsV", "bbHLTg0", "setTncData", "tncData", "dNE3s", "Lnc/Jg4Z0Io9;", "getGameData", "()Lnc/Jg4Z0Io9;", "setGameData", "gameData", "i2VlO", "Lnc/MY3jR;", "getCampaignData", "()Lnc/MY3jR;", "campaignData", "zigsCJW", "campaignResponse", "pYrsb", "showNetworkError", "p5ixf7A", "showError", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GameCampainViewModel extends Q5YIo {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public Jg4Z0Io9 gameData;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public p411nc.MY3jR campaignData;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Dp.AAnYcst repository;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public AfGFIA _showError = new AfGFIA();

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public AfGFIA _showNetworkError = new AfGFIA();

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public AfGFIA activateOfferDetailModel = new AfGFIA();

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public AfGFIA gameOfferDetail = new AfGFIA();

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public AfGFIA _nodata = new AfGFIA();

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public AfGFIA isCampaignData = new AfGFIA();

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public AfGFIA tncData = new AfGFIA();

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public AfGFIA campaignResponse = new AfGFIA();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd {
        public AAnYcst() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(XbU7b it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (it2 instanceof XbU7b.RFQ3AA8) {
                Object objEszJ2B0a = ((XbU7b.RFQ3AA8) it2).eszJ2B0a();
                if (objEszJ2B0a instanceof CashBackBaseMyOfferModalV4) {
                    GameCampainViewModel.this.getActivateOfferDetailModel().setValue(GameCampainViewModel.this.mO2eijT((CashBackBaseMyOfferModalV4) objEszJ2B0a));
                    return;
                }
                return;
            }
            if (it2 instanceof XbU7b.MY3jR) {
                GameCampainViewModel.this.getActivateOfferDetailModel().setValue(Zp.RFQ3AA8.GU39Hcg.eszJ2B0a.rjljd6i());
                return;
            }
            if (it2 instanceof XbU7b.N1vNRFSd) {
                GameCampainViewModel.this._showNetworkError.setValue(((XbU7b.N1vNRFSd) it2).eszJ2B0a());
                GameCampainViewModel.this.getActivateOfferDetailModel().setValue(Zp.RFQ3AA8.GU39Hcg.eszJ2B0a.rjljd6i());
            } else if (it2 instanceof XbU7b.AAnYcst) {
                GameCampainViewModel.this.getActivateOfferDetailModel().setValue(Zp.RFQ3AA8.GU39Hcg.eszJ2B0a.eszJ2B0a());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements RNKsLmd {
        public LNd998w() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(XbU7b it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (!(it2 instanceof XbU7b.RFQ3AA8)) {
                if (!(it2 instanceof XbU7b.MY3jR)) {
                    if (it2 instanceof XbU7b.N1vNRFSd) {
                        GameCampainViewModel.this._showNetworkError.setValue(((XbU7b.N1vNRFSd) it2).eszJ2B0a());
                        return;
                    }
                    return;
                } else {
                    AfGFIA afGFIA = GameCampainViewModel.this._showError;
                    NetworkCustomError networkCustomErrorEszJ2B0a = ((XbU7b.MY3jR) it2).eszJ2B0a();
                    Intrinsics.checkNotNull(networkCustomErrorEszJ2B0a);
                    afGFIA.setValue(networkCustomErrorEszJ2B0a);
                    return;
                }
            }
            Object objEszJ2B0a = ((XbU7b.RFQ3AA8) it2).eszJ2B0a();
            if (objEszJ2B0a instanceof CashBackGameDetailV4) {
                CashBackGameDetailV4 cashBackGameDetailV4 = (CashBackGameDetailV4) objEszJ2B0a;
                if (cashBackGameDetailV4.getStatus() == 1 && cashBackGameDetailV4.getData() != null) {
                    AfGFIA gameOfferDetail = GameCampainViewModel.this.getGameOfferDetail();
                    GameCampainViewModel gameCampainViewModel = GameCampainViewModel.this;
                    Jg4Z0Io9 data = cashBackGameDetailV4.getData();
                    Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                    gameOfferDetail.setValue(gameCampainViewModel.kHUok5hr(data));
                    return;
                }
                if (cashBackGameDetailV4.getErrors() == null || cashBackGameDetailV4.getErrors().size() <= 0) {
                    GameCampainViewModel.this.get_nodata().setValue(Boolean.TRUE);
                    return;
                }
                AfGFIA afGFIA2 = GameCampainViewModel.this._showError;
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                SFMiYa sFMiYa = cashBackGameDetailV4.getErrors().get(0);
                Intrinsics.checkNotNullExpressionValue(sFMiYa, "get(...)");
                NetworkCustomError networkCustomErrorEszJ2B0a2 = new XbU7b.MY3jR(objEszJ2B0a, companion.cn2fu(sFMiYa), 0).eszJ2B0a();
                if (networkCustomErrorEszJ2B0a2 == null) {
                    networkCustomErrorEszJ2B0a2 = new NetworkCustomError();
                }
                afGFIA2.setValue(networkCustomErrorEszJ2B0a2);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RNKsLmd {
        public MY3jR() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(XbU7b it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (it2 instanceof XbU7b.RFQ3AA8) {
                Object objEszJ2B0a = ((XbU7b.RFQ3AA8) it2).eszJ2B0a();
                if (objEszJ2B0a instanceof CashBackBaseMyOfferModalV4) {
                    GameCampainViewModel.this.getActivateOfferDetailModel().setValue(GameCampainViewModel.this.mO2eijT((CashBackBaseMyOfferModalV4) objEszJ2B0a));
                    return;
                }
                return;
            }
            if (it2 instanceof XbU7b.MY3jR) {
                GameCampainViewModel.this.getActivateOfferDetailModel().setValue(Zp.RFQ3AA8.GU39Hcg.eszJ2B0a.rjljd6i());
                return;
            }
            if (it2 instanceof XbU7b.N1vNRFSd) {
                GameCampainViewModel.this._showNetworkError.setValue(((XbU7b.N1vNRFSd) it2).eszJ2B0a());
                GameCampainViewModel.this.getActivateOfferDetailModel().setValue(Zp.RFQ3AA8.GU39Hcg.eszJ2B0a.rjljd6i());
            } else if (it2 instanceof XbU7b.AAnYcst) {
                GameCampainViewModel.this.getActivateOfferDetailModel().setValue(Zp.RFQ3AA8.GU39Hcg.eszJ2B0a.eszJ2B0a());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements RNKsLmd {
        public N1vNRFSd() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(XbU7b it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (!(it2 instanceof XbU7b.RFQ3AA8)) {
                if (!(it2 instanceof XbU7b.MY3jR)) {
                    if ((it2 instanceof XbU7b.AAnYcst) || !(it2 instanceof XbU7b.N1vNRFSd)) {
                        return;
                    }
                    GameCampainViewModel.this._showNetworkError.setValue(((XbU7b.N1vNRFSd) it2).eszJ2B0a());
                    return;
                }
                XbU7b.MY3jR mY3jR = (XbU7b.MY3jR) it2;
                if (mY3jR.aXYSYCVY() instanceof CashBackBaseTNCModal) {
                    AfGFIA afGFIA = GameCampainViewModel.this._showError;
                    NetworkCustomError networkCustomErrorEszJ2B0a = mY3jR.eszJ2B0a();
                    Intrinsics.checkNotNull(networkCustomErrorEszJ2B0a);
                    afGFIA.setValue(networkCustomErrorEszJ2B0a);
                    return;
                }
                return;
            }
            Object objEszJ2B0a = ((XbU7b.RFQ3AA8) it2).eszJ2B0a();
            if (objEszJ2B0a instanceof CashBackBaseTNCModal) {
                CashBackBaseTNCModal cashBackBaseTNCModal = (CashBackBaseTNCModal) objEszJ2B0a;
                if (cashBackBaseTNCModal.getStatus() == 1 && cashBackBaseTNCModal.getData() != null) {
                    GameCampainViewModel.this.getTncData().setValue(cashBackBaseTNCModal.getData().getTerms());
                    return;
                }
                if (cashBackBaseTNCModal.getErrors() == null || cashBackBaseTNCModal.getErrors().size() <= 0) {
                    return;
                }
                AfGFIA afGFIA2 = GameCampainViewModel.this._showError;
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                SFMiYa sFMiYa = cashBackBaseTNCModal.getErrors().get(0);
                Intrinsics.checkNotNullExpressionValue(sFMiYa, "get(...)");
                NetworkCustomError networkCustomErrorEszJ2B0a2 = new XbU7b.MY3jR(objEszJ2B0a, companion.cn2fu(sFMiYa), 0).eszJ2B0a();
                if (networkCustomErrorEszJ2B0a2 == null) {
                    networkCustomErrorEszJ2B0a2 = new NetworkCustomError();
                }
                afGFIA2.setValue(networkCustomErrorEszJ2B0a2);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements RNKsLmd {
        public RFQ3AA8() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(XbU7b it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (!(it2 instanceof XbU7b.RFQ3AA8)) {
                if (!(it2 instanceof XbU7b.MY3jR)) {
                    if (it2 instanceof XbU7b.N1vNRFSd) {
                        GameCampainViewModel.this._showNetworkError.setValue(((XbU7b.N1vNRFSd) it2).eszJ2B0a());
                        return;
                    }
                    return;
                } else {
                    AfGFIA afGFIA = GameCampainViewModel.this._showError;
                    NetworkCustomError networkCustomErrorEszJ2B0a = ((XbU7b.MY3jR) it2).eszJ2B0a();
                    Intrinsics.checkNotNull(networkCustomErrorEszJ2B0a);
                    afGFIA.setValue(networkCustomErrorEszJ2B0a);
                    return;
                }
            }
            Object objEszJ2B0a = ((XbU7b.RFQ3AA8) it2).eszJ2B0a();
            if (objEszJ2B0a instanceof CashBackBaseNewOfferDetailV4) {
                CashBackBaseNewOfferDetailV4 cashBackBaseNewOfferDetailV4 = (CashBackBaseNewOfferDetailV4) objEszJ2B0a;
                if (cashBackBaseNewOfferDetailV4.getStatus() == 1 && cashBackBaseNewOfferDetailV4.getData() != null) {
                    GameCampainViewModel.this.zY0gbzI(cashBackBaseNewOfferDetailV4);
                    return;
                }
                if (cashBackBaseNewOfferDetailV4.getErrors() == null || cashBackBaseNewOfferDetailV4.getErrors().size() <= 0) {
                    GameCampainViewModel.this.get_nodata().setValue(Boolean.TRUE);
                    return;
                }
                AfGFIA afGFIA2 = GameCampainViewModel.this._showError;
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                SFMiYa sFMiYa = cashBackBaseNewOfferDetailV4.getErrors().get(0);
                Intrinsics.checkNotNullExpressionValue(sFMiYa, "get(...)");
                NetworkCustomError networkCustomErrorEszJ2B0a2 = new XbU7b.MY3jR(objEszJ2B0a, companion.cn2fu(sFMiYa), 0).eszJ2B0a();
                if (networkCustomErrorEszJ2B0a2 == null) {
                    networkCustomErrorEszJ2B0a2 = new NetworkCustomError();
                }
                afGFIA2.setValue(networkCustomErrorEszJ2B0a2);
            }
        }
    }

    /* JADX INFO: renamed from: bbHLTg0, reason: from getter */
    public final AfGFIA getTncData() {
        return this.tncData;
    }

    public final GameOfferDetailModel fxjjp3L(p411nc.MY3jR response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.campaignData = response;
        this.campaignResponse.postValue(response);
        GameOfferDetailModel gameOfferDetailModel = new GameOfferDetailModel();
        gameOfferDetailModel.backgroundImageUrl = response.getBackgroundImageUrl();
        gameOfferDetailModel.thumbnail = response.getNewOffersImageUrl();
        String offerKeyword = response.getOfferKeyword();
        Intrinsics.checkNotNullExpressionValue(offerKeyword, "getOfferKeyword(...)");
        gameOfferDetailModel.title = StringsKt.capitalize(StringsKt.replace$default(offerKeyword, SDKConstants.Amount_KEY, "", false, 4, (Object) null));
        gameOfferDetailModel.cashbackText = response.getOfferTextOverride();
        gameOfferDetailModel.cashbackDescription = response.getShortDescription();
        gameOfferDetailModel.ctaLink = response.getDeeplinkUrl();
        gameOfferDetailModel.ctaText = response.getProgressScreenCta();
        gameOfferDetailModel.tnc = response.getTnc();
        gameOfferDetailModel.autoActivate = response.isAutoActivate();
        gameOfferDetailModel.validityText = response.getValidUpto();
        gameOfferDetailModel.isGameCampaign = false;
        gameOfferDetailModel.showCTA = response.getDeepLink().booleanValue();
        gameOfferDetailModel.mCampaignId = String.valueOf(response.getId());
        this.isCampaignData.setValue(Boolean.TRUE);
        return gameOfferDetailModel;
    }

    public final Dp.AAnYcst hk3cm() {
        Dp.AAnYcst aAnYcst = this.repository;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("repository");
        return null;
    }

    /* JADX INFO: renamed from: i8UtiT, reason: from getter */
    public final AfGFIA getGameOfferDetail() {
        return this.gameOfferDetail;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0169  */
    public final GameOfferDetailModel kHUok5hr(Jg4Z0Io9 response) {
        ArrayList arrayList;
        p411nc.RFQ3AA8 rfq3aa8;
        Lx1jI stages;
        boolean z10;
        TransactionsInfo transactionsInfo;
        p411nc.MY3jR campaign;
        p411nc.MY3jR campaign2;
        p411nc.MY3jR campaign3;
        Intrinsics.checkNotNullParameter(response, "response");
        this.gameData = response;
        NUIvmoc info = response.getInfo();
        Integer numValueOf = null;
        ArrayList<p411nc.RFQ3AA8> transactions = info != null ? info.getTransactions() : null;
        GameOfferDetailModel gameOfferDetailModel = new GameOfferDetailModel();
        gameOfferDetailModel.backgroundImageUrl = response.getInfo().getCampaign().getBackgroundImageUrl();
        gameOfferDetailModel.thumbnail = response.getInfo().getCampaign().getNewOffersImageUrl();
        String offerKeyword = response.getInfo().getCampaign().getOfferKeyword();
        Intrinsics.checkNotNullExpressionValue(offerKeyword, "getOfferKeyword(...)");
        gameOfferDetailModel.title = StringsKt.capitalize(StringsKt.replace$default(offerKeyword, SDKConstants.Amount_KEY, "", false, 4, (Object) null));
        gameOfferDetailModel.cashbackText = response.getInfo().getCampaign().getOfferTextOverride();
        String status = response.getStatus();
        int i10 = 0;
        boolean zEquals = status != null ? status.equals(Zp.RFQ3AA8.GU39Hcg.eszJ2B0a.ivfTYNl()) : false;
        gameOfferDetailModel.isExpiredGame = zEquals;
        if (zEquals) {
            gameOfferDetailModel.cashbackDescription = response.getInfo().getGameExpiryReason();
        } else {
            if (transactions != null) {
                arrayList = new ArrayList();
                for (Object obj : transactions) {
                    p411nc.RFQ3AA8 rfq3aa9 = (p411nc.RFQ3AA8) obj;
                    if (Intrinsics.areEqual(rfq3aa9.getStage(), response.getCurrentStage()) && rfq3aa9.getStages() != null) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            if ((arrayList != null ? arrayList.size() : 0) > 0) {
                gameOfferDetailModel.cashbackDescription = (arrayList == null || (rfq3aa8 = (p411nc.RFQ3AA8) arrayList.get(0)) == null || (stages = rfq3aa8.getStages()) == null) ? null : stages.getStageProgressConstruct();
            }
        }
        gameOfferDetailModel.ctaLink = response.getInfo().getCampaign().getDeeplinkUrl();
        gameOfferDetailModel.ctaText = response.getInfo().getCampaign().getProgressScreenCta();
        gameOfferDetailModel.tnc = response.getInfo().getCampaign().getTnc();
        NUIvmoc info2 = response.getInfo();
        if (info2 != null && (campaign3 = info2.getCampaign()) != null) {
            numValueOf = Integer.valueOf(campaign3.getId());
        }
        gameOfferDetailModel.mCampaignId = String.valueOf(numValueOf);
        String status2 = response.getStatus();
        Zp.RFQ3AA8.GU39Hcg.MY3jR mY3jR = Zp.RFQ3AA8.GU39Hcg.eszJ2B0a;
        gameOfferDetailModel.autoActivate = !status2.equals(mY3jR.osx7Pl0E());
        if (!response.getStatus().equals(mY3jR.osx7Pl0E())) {
            if (response.getStatus().equals(mY3jR.dUI84())) {
                NUIvmoc info3 = response.getInfo();
                z10 = (info3 == null || (campaign2 = info3.getCampaign()) == null) ? false : Intrinsics.areEqual(campaign2.getDeepLink(), Boolean.TRUE);
            }
        }
        gameOfferDetailModel.showCTA = z10;
        gameOfferDetailModel.isGameCampaign = true;
        NUIvmoc info4 = response.getInfo();
        gameOfferDetailModel.showTimeLine = (info4 == null || (campaign = info4.getCampaign()) == null) ? false : campaign.isShowGameProgress();
        gameOfferDetailModel.doneTxnCount = Integer.valueOf(response.getSuccessTxnCount());
        gameOfferDetailModel.totalTxnCount = Integer.valueOf(response.getTotalTxnCount());
        ArrayList<TransactionsInfo> arrayList2 = new ArrayList<>();
        if (transactions != null) {
            Iterator<p411nc.RFQ3AA8> it2 = transactions.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            int i11 = 0;
            while (it2.hasNext()) {
                p411nc.RFQ3AA8 next = it2.next();
                String status3 = next.getStatus();
                Zp.RFQ3AA8.Bv3FS.MY3jR mY3jR2 = Zp.RFQ3AA8.Bv3FS.eszJ2B0a;
                if (!Intrinsics.areEqual(status3, mY3jR2.eszJ2B0a())) {
                    if (Intrinsics.areEqual(next.getStatus(), mY3jR2.aXYSYCVY())) {
                        transactionsInfo = new TransactionsInfo();
                        transactionsInfo.setSuccessful(true);
                        gameOfferDetailModel.completedTimelineCount++;
                        if (next.getStages() != null) {
                            transactionsInfo.setStageCompleted(true);
                            String stageProgressConstruct = next.getStages().getStageProgressConstruct();
                            if (stageProgressConstruct != null) {
                                transactionsInfo.setCashBackText(stageProgressConstruct);
                            }
                        }
                    } else {
                        transactionsInfo = new TransactionsInfo();
                        if (next.getStages() != null) {
                            transactionsInfo.setStageCompleted(true);
                            String stageProgressConstruct2 = next.getStages().getStageProgressConstruct();
                            if (stageProgressConstruct2 != null) {
                                transactionsInfo.setCashBackText(stageProgressConstruct2);
                            }
                        }
                    }
                    transactionsInfo.setStage(i11);
                    i11++;
                    arrayList2.add(transactionsInfo);
                }
            }
            Iterator<TransactionsInfo> it3 = arrayList2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    i10 = -1;
                    break;
                }
                if (!it3.next().getIsSuccessful()) {
                    break;
                }
                i10++;
            }
            gameOfferDetailModel.currentPayment = i10;
        }
        gameOfferDetailModel.transactionsInfos = arrayList2;
        gameOfferDetailModel.validityText = response.getGameExpiry();
        gameOfferDetailModel.mCampaignId = String.valueOf(response.getInfo().getCampaign().getId());
        String id2 = response.getId();
        if (id2 != null) {
            gameOfferDetailModel.mGameId = id2.toString();
        }
        this.isCampaignData.setValue(Boolean.FALSE);
        return gameOfferDetailModel;
    }

    public final void lAA5v0F(Jg4Z0Io9 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.gameOfferDetail.setValue(kHUok5hr(data));
    }

    public final void lLajV96G(p411nc.MY3jR data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.gameOfferDetail.setValue(fxjjp3L(data));
    }

    public final List lRish(GameOfferDetailModel gameGameOfferDetailModel, String paymentDoneString, String timelineToText, String timelineDoneText) {
        Intrinsics.checkNotNullParameter(gameGameOfferDetailModel, "gameGameOfferDetailModel");
        Intrinsics.checkNotNullParameter(paymentDoneString, "paymentDoneString");
        Intrinsics.checkNotNullParameter(timelineToText, "timelineToText");
        Intrinsics.checkNotNullParameter(timelineDoneText, "timelineDoneText");
        if (gameGameOfferDetailModel.completedTimelineCount <= 1) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        TransactionsInfo transactionsInfo = gameGameOfferDetailModel.transactionsInfos.get(0);
        Intrinsics.checkNotNullExpressionValue(transactionsInfo, "get(...)");
        arrayList.add(transactionsInfo);
        TransactionsInfo transactionsInfo2 = (TransactionsInfo) arrayList.get(0);
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        transactionsInfo2.setMessage(companion.gbFHS2(transactionsInfo2.getStage() + 1) + timelineToText + companion.gbFHS2(gameGameOfferDetailModel.completedTimelineCount) + paymentDoneString + timelineDoneText);
        Iterator<TransactionsInfo> it2 = gameGameOfferDetailModel.transactionsInfos.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            TransactionsInfo next = it2.next();
            if (!next.getIsSuccessful()) {
                Intrinsics.checkNotNull(next);
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public final String mO2eijT(CashBackBaseMyOfferModalV4 response) {
        Intrinsics.checkNotNullParameter(response, "response");
        String str = new String();
        if (response.getStatus() == 1 && response.getData() != null) {
            String strOZ7qYn = Zp.RFQ3AA8.GU39Hcg.eszJ2B0a.oZ7qYn();
            Jg4Z0Io9 data = response.getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            lAA5v0F(data);
            return strOZ7qYn;
        }
        if (response.getErrors() == null || response.getErrors().size() <= 0) {
            return str;
        }
        String strRjljd6i = Zp.RFQ3AA8.GU39Hcg.eszJ2B0a.rjljd6i();
        AfGFIA afGFIA = this._showError;
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        SFMiYa sFMiYa = response.getErrors().get(0);
        Intrinsics.checkNotNullExpressionValue(sFMiYa, "get(...)");
        afGFIA.setValue(companion.cn2fu(sFMiYa));
        return strRjljd6i;
    }

    public final void mdZSo(boolean offerAccepted, String campaignId) {
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        hk3cm().aXYSYCVY(campaignId, "", offerAccepted ? "ACCEPT_OFFER" : "REJECT_OFFER").observeForever(new AAnYcst());
    }

    public final void n40GqHTQ(String gameCampaignId) {
        Intrinsics.checkNotNullParameter(gameCampaignId, "gameCampaignId");
        hk3cm().eLbhX59K(gameCampaignId).observeForever(new RFQ3AA8());
    }

    public final ZKBAd p5ixf7A() {
        return this._showError;
    }

    /* JADX INFO: renamed from: pRC4y, reason: from getter */
    public final AfGFIA getActivateOfferDetailModel() {
        return this.activateOfferDetailModel;
    }

    public final ZKBAd pYrsb() {
        return this._showNetworkError;
    }

    public final void t6NhO2(String tncUrl) {
        Intrinsics.checkNotNullParameter(tncUrl, "tncUrl");
        hk3cm().eszJ2B0a(tncUrl).observeForever(new N1vNRFSd());
    }

    public final ZKBAd ueK9oLv() {
        if (this.gameData != null) {
            AfGFIA afGFIA = new AfGFIA();
            afGFIA.setValue(this.gameData);
            return afGFIA;
        }
        if (this.campaignData == null) {
            return null;
        }
        AfGFIA afGFIA2 = new AfGFIA();
        afGFIA2.setValue(this.campaignData);
        return afGFIA2;
    }

    public final void vY04b(String gameId) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        hk3cm().zDWsfFRp(gameId).observeForever(new LNd998w());
    }

    /* JADX INFO: renamed from: vZ7b2, reason: from getter */
    public final AfGFIA getCampaignResponse() {
        return this.campaignResponse;
    }

    public final void wsnPLH(boolean offerAccepted) {
        String string;
        NUIvmoc info;
        p411nc.MY3jR campaign;
        String id2;
        String str = offerAccepted ? "ACCEPT_OFFER" : "REJECT_OFFER";
        Dp.AAnYcst aAnYcstHk3cm = hk3cm();
        p411nc.MY3jR mY3jR = this.campaignData;
        String string2 = null;
        if ((mY3jR != null ? Integer.valueOf(mY3jR.getId()) : null) != null) {
            p411nc.MY3jR mY3jR2 = this.campaignData;
            Integer numValueOf = mY3jR2 != null ? Integer.valueOf(mY3jR2.getId()) : null;
            Intrinsics.checkNotNull(numValueOf);
            string = String.valueOf(numValueOf.intValue());
        } else {
            Jg4Z0Io9 jg4Z0Io9 = this.gameData;
            if (jg4Z0Io9 == null || (info = jg4Z0Io9.getInfo()) == null || (campaign = info.getCampaign()) == null || (string = Integer.valueOf(campaign.getId()).toString()) == null) {
                string = "";
            }
        }
        Jg4Z0Io9 jg4Z0Io10 = this.gameData;
        if (jg4Z0Io10 != null && (id2 = jg4Z0Io10.getId()) != null) {
            string2 = id2.toString();
        }
        aAnYcstHk3cm.aXYSYCVY(string, string2, str).observeForever(new MY3jR());
    }

    public final void xaBTL6e(AfGFIA afGFIA) {
        Intrinsics.checkNotNullParameter(afGFIA, "<set-?>");
        this.activateOfferDetailModel = afGFIA;
    }

    public final void zY0gbzI(CashBackBaseNewOfferDetailV4 response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.getData() != null && response.getData().campaign != null) {
            AfGFIA afGFIA = this.gameOfferDetail;
            p411nc.MY3jR campaign = response.getData().campaign;
            Intrinsics.checkNotNullExpressionValue(campaign, "campaign");
            afGFIA.setValue(fxjjp3L(campaign));
            return;
        }
        if (response.getData() == null || response.getData().supercashGame == null) {
            return;
        }
        AfGFIA afGFIA2 = this.gameOfferDetail;
        Jg4Z0Io9 supercashGame = response.getData().supercashGame;
        Intrinsics.checkNotNullExpressionValue(supercashGame, "supercashGame");
        afGFIA2.setValue(kHUok5hr(supercashGame));
    }

    /* JADX INFO: renamed from: znIff, reason: from getter */
    public final AfGFIA get_nodata() {
        return this._nodata;
    }
}
