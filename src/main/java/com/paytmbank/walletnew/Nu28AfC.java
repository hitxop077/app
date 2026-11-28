package com.paytmbank.walletnew;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.internal.SfDiffCallback;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Nu28AfC extends SfDiffCallback {
    @Override // net.one97.storefront.client.internal.SfDiffCallback, androidx.recyclerview.widget.JQAVH.XbU7b
    public boolean areContentsTheSame(Object oldItem, Object newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if ((oldItem instanceof AmPaytmBalance) && (newItem instanceof AmPaytmBalance)) {
            AmPaytmBalance amPaytmBalance = (AmPaytmBalance) oldItem;
            AmPaytmBalance amPaytmBalance2 = (AmPaytmBalance) newItem;
            return Intrinsics.areEqual(amPaytmBalance.getTitle(), amPaytmBalance2.getTitle()) && Intrinsics.areEqual(amPaytmBalance.getImageUrl(), amPaytmBalance2.getImageUrl()) && eszJ2B0a(amPaytmBalance.getTopCtaItemList(), amPaytmBalance2.getTopCtaItemList());
        }
        if ((oldItem instanceof WalletInteropItem) && (newItem instanceof WalletInteropItem)) {
            WalletInteropItem walletInteropItem = (WalletInteropItem) oldItem;
            WalletInteropItem walletInteropItem2 = (WalletInteropItem) newItem;
            return Intrinsics.areEqual(walletInteropItem.getTitle(), walletInteropItem2.getTitle()) && eszJ2B0a(walletInteropItem.getCtaItemList(), walletInteropItem2.getCtaItemList());
        }
        if ((oldItem instanceof AddMoneyItem) && (newItem instanceof AddMoneyItem)) {
            AddMoneyItem addMoneyItem = (AddMoneyItem) oldItem;
            AddMoneyItem addMoneyItem2 = (AddMoneyItem) newItem;
            return Intrinsics.areEqual(addMoneyItem.getTitle(), addMoneyItem2.getTitle()) && Intrinsics.areEqual(addMoneyItem.getPrefilledValueId(), addMoneyItem2.getPrefilledValueId()) && Intrinsics.areEqual(addMoneyItem.getPrefilledCtCampaignId(), addMoneyItem2.getPrefilledCtCampaignId()) && Intrinsics.areEqual(addMoneyItem.getOfferId(), addMoneyItem2.getOfferId()) && Intrinsics.areEqual(addMoneyItem.getOfferCtCampaignId(), addMoneyItem2.getOfferCtCampaignId()) && eszJ2B0a(addMoneyItem.getSuggestionAmountList(), addMoneyItem2.getSuggestionAmountList()) && addMoneyItem.getIsAAMSubscribed() == addMoneyItem2.getIsAAMSubscribed();
        }
        if (!(oldItem instanceof WalletTransitCardItem) || !(newItem instanceof WalletTransitCardItem)) {
            return super.areContentsTheSame(oldItem, newItem);
        }
        WalletTransitCardItem walletTransitCardItem = (WalletTransitCardItem) oldItem;
        WalletTransitCardItem walletTransitCardItem2 = (WalletTransitCardItem) newItem;
        return Intrinsics.areEqual(walletTransitCardItem.getTitle(), walletTransitCardItem2.getTitle()) && Intrinsics.areEqual(walletTransitCardItem.getCardImageURL(), walletTransitCardItem2.getCardImageURL()) && walletTransitCardItem.getWalletCards().size() == walletTransitCardItem2.getWalletCards().size();
    }

    @Override // net.one97.storefront.client.internal.SfDiffCallback, androidx.recyclerview.widget.JQAVH.XbU7b
    public boolean areItemsTheSame(Object oldItem, Object newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if ((oldItem instanceof AmPaytmBalance) && (newItem instanceof AmPaytmBalance)) {
            return ((AmPaytmBalance) oldItem).getId() == ((AmPaytmBalance) newItem).getId();
        }
        if ((oldItem instanceof WalletInteropItem) && (newItem instanceof WalletInteropItem)) {
            return ((WalletInteropItem) oldItem).getId() == ((WalletInteropItem) newItem).getId();
        }
        if ((oldItem instanceof AddMoneyItem) && (newItem instanceof AddMoneyItem)) {
            return ((AddMoneyItem) oldItem).getId() == ((AddMoneyItem) newItem).getId();
        }
        if ((oldItem instanceof WalletTransitCardItem) && (newItem instanceof WalletTransitCardItem)) {
            return ((WalletTransitCardItem) oldItem).getId() == ((WalletTransitCardItem) newItem).getId();
        }
        return super.areItemsTheSame(oldItem, newItem);
    }

    public final boolean eszJ2B0a(List list, List list2) {
        if (list == null || list2 == null || list.size() != list2.size()) {
            return false;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            Object obj2 = list2.get(i10);
            if ((obj instanceof AmCta) && (obj2 instanceof AmCta)) {
                AmCta amCta = (AmCta) obj;
                AmCta amCta2 = (AmCta) obj2;
                if (!Intrinsics.areEqual(amCta.getId(), amCta2.getId()) || !Intrinsics.areEqual(amCta.getCtCampaignId(), amCta2.getCtCampaignId())) {
                    return false;
                }
            } else if ((obj instanceof WalletInteropCtaItem) && (obj2 instanceof WalletInteropCtaItem)) {
                WalletInteropCtaItem walletInteropCtaItem = (WalletInteropCtaItem) obj;
                WalletInteropCtaItem walletInteropCtaItem2 = (WalletInteropCtaItem) obj2;
                if (!Intrinsics.areEqual(walletInteropCtaItem.getId(), walletInteropCtaItem2.getId()) || !Intrinsics.areEqual(walletInteropCtaItem.getCtCampaignId(), walletInteropCtaItem2.getCtCampaignId())) {
                    return false;
                }
            } else if ((obj instanceof AmSuggestionAmount) && (obj2 instanceof AmSuggestionAmount)) {
                AmSuggestionAmount amSuggestionAmount = (AmSuggestionAmount) obj;
                AmSuggestionAmount amSuggestionAmount2 = (AmSuggestionAmount) obj2;
                if (!Intrinsics.areEqual(amSuggestionAmount.getId(), amSuggestionAmount2.getId()) || !Intrinsics.areEqual(amSuggestionAmount.getCtCampaignId(), amSuggestionAmount2.getCtCampaignId())) {
                    return false;
                }
            }
        }
        return true;
    }
}
