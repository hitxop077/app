package net.one97.paytm.common.entity.vipcashback;

import java.util.List;
import p411nc.Jg4Z0Io9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class PostTxnScratchCardWrapper {
    private boolean isStageComplete;
    private List<ScratchCard> scratchCards;
    private Jg4Z0Io9 vipCashBackOfferV4;

    public List<ScratchCard> getScratchCards() {
        return this.scratchCards;
    }

    public Jg4Z0Io9 getVipCashBackOfferV4() {
        return this.vipCashBackOfferV4;
    }

    public boolean isStageComplete() {
        return this.isStageComplete;
    }

    public void setScratchCards(List<ScratchCard> list) {
        this.scratchCards = list;
    }

    public void setStageComplete(boolean z10) {
        this.isStageComplete = z10;
    }

    public void setVipCashBackOfferV4(Jg4Z0Io9 jg4Z0Io9) {
        this.vipCashBackOfferV4 = jg4Z0Io9;
    }
}
