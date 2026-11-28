package com.paytm.android.pd.tomobilenew.adapters;

import com.paytm.android.pd.tomobile.entity.ContactDetail;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AXWzg4r extends androidx.recyclerview.widget.JQAVH.XbU7b {
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public boolean areItemsTheSame(IJRDataModel oldItem, IJRDataModel newItem) {
        String cmId;
        String cmId2;
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if (!(oldItem instanceof ContactDetail) || !(newItem instanceof ContactDetail)) {
            if ((oldItem instanceof com.paytm.android.pd.tomobile.entity.N1vNRFSd) && (newItem instanceof com.paytm.android.pd.tomobile.entity.N1vNRFSd)) {
                return ((com.paytm.android.pd.tomobile.entity.N1vNRFSd) oldItem).getGroupId() == ((com.paytm.android.pd.tomobile.entity.N1vNRFSd) newItem).getGroupId();
            }
            return (oldItem instanceof com.paytm.android.pd.tomobile.entity.Bv3FS) && (newItem instanceof com.paytm.android.pd.tomobile.entity.Bv3FS) && ((com.paytm.android.pd.tomobile.entity.Bv3FS) oldItem).getGroupId() == ((com.paytm.android.pd.tomobile.entity.Bv3FS) newItem).getGroupId();
        }
        ContactDetail contactDetail = (ContactDetail) oldItem;
        if (contactDetail.getCmId() == null) {
            ContactDetail contactDetail2 = (ContactDetail) newItem;
            if (contactDetail2.getCmId() != null) {
                cmId = contactDetail.getCmId();
                cmId2 = ((ContactDetail) newItem).getCmId();
            } else {
                cmId = contactDetail.getVpa();
                cmId2 = contactDetail2.getVpa();
            }
        } else {
            cmId = contactDetail.getCmId();
            cmId2 = ((ContactDetail) newItem).getCmId();
        }
        return Intrinsics.areEqual(cmId, cmId2);
    }

    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public boolean areContentsTheSame(IJRDataModel oldItem, IJRDataModel newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if ((oldItem instanceof ContactDetail) && (newItem instanceof ContactDetail)) {
            ContactDetail contactDetail = (ContactDetail) oldItem;
            ContactDetail contactDetail2 = (ContactDetail) newItem;
            return Intrinsics.areEqual(contactDetail.getContactId(), contactDetail2.getContactId()) && Intrinsics.areEqual(contactDetail.getContactName(), contactDetail2.getContactName()) && Intrinsics.areEqual(contactDetail.getDisplayName(), contactDetail2.getDisplayName()) && Intrinsics.areEqual(contactDetail.getDisplayProfileHex(), contactDetail2.getDisplayProfileHex()) && Intrinsics.areEqual(contactDetail.getDisplayImageUrl(), contactDetail2.getDisplayImageUrl()) && Intrinsics.areEqual(contactDetail.getShowBusinessTag(), contactDetail2.getShowBusinessTag()) && Intrinsics.areEqual(contactDetail.getShowVerifiedTick(), contactDetail2.getShowVerifiedTick()) && Intrinsics.areEqual(contactDetail.getShowContactDataInMapperResult(), contactDetail2.getShowContactDataInMapperResult()) && Intrinsics.areEqual(contactDetail.getInputStringCheck(), contactDetail2.getInputStringCheck()) && Intrinsics.areEqual(contactDetail.getPrimaryPhoneNumber(), contactDetail2.getPrimaryPhoneNumber()) && Intrinsics.areEqual(contactDetail.getContactDisplayDetail(), contactDetail2.getContactDisplayDetail()) && Intrinsics.areEqual(contactDetail.getSubText2(), contactDetail2.getSubText2()) && Intrinsics.areEqual(contactDetail.getIsReceiverItem(), contactDetail2.getIsReceiverItem());
        }
        if ((oldItem instanceof com.paytm.android.pd.tomobile.entity.N1vNRFSd) && (newItem instanceof com.paytm.android.pd.tomobile.entity.N1vNRFSd)) {
            return Intrinsics.areEqual(((com.paytm.android.pd.tomobile.entity.N1vNRFSd) oldItem).getTitle(), ((com.paytm.android.pd.tomobile.entity.N1vNRFSd) newItem).getTitle());
        }
        return (oldItem instanceof com.paytm.android.pd.tomobile.entity.Bv3FS) && (newItem instanceof com.paytm.android.pd.tomobile.entity.Bv3FS) && ((com.paytm.android.pd.tomobile.entity.Bv3FS) oldItem).getGroupId() == ((com.paytm.android.pd.tomobile.entity.Bv3FS) newItem).getGroupId();
    }
}
