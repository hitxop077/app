package com.paytm.android.chat.usecase.moneytransfer;

import com.paytm.android.chat.bean.UserMetaData;
import com.paytm.android.chat.data.db.room.entry.DBUserEntry;
import com.paytm.android.chat.utils.AppUtilKt;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class SFMiYa implements VVpVRy {
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eszJ2B0a;

    public SFMiYa(com.paytm.android.chat.data.repository.RFQ3AA8 repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.eszJ2B0a = repository;
    }

    @Override // com.paytm.android.chat.usecase.moneytransfer.VVpVRy
    public Object eszJ2B0a(p672w2.U080F u080f, String str, String str2, ChatUserType chatUserType, String str3, Continuation continuation) {
        Object next;
        UserMetaData userMetaDataAsrpyB;
        if (chatUserType == null) {
            return Unit.INSTANCE;
        }
        if (str3 == null) {
            return Unit.INSTANCE;
        }
        Iterator it2 = u080f.oqgjooY().iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            G2.VI3TfJlk vI3TfJlk = (G2.VI3TfJlk) next;
            if (chatUserType == vI3TfJlk.sgXstV() && Intrinsics.areEqual(str3, vI3TfJlk.eszJ2B0a())) {
                break;
            }
        }
        G2.VI3TfJlk vI3TfJlk2 = (G2.VI3TfJlk) next;
        if (!com.paytm.android.chat.Bv3FS.yxejkub(vI3TfJlk2 != null ? vI3TfJlk2.aB0u11() : null)) {
            return Unit.INSTANCE;
        }
        if ((vI3TfJlk2 == null || (userMetaDataAsrpyB = vI3TfJlk2.asrpyB()) == null) ? false : Intrinsics.areEqual(userMetaDataAsrpyB.getIsNameMigrated(), Boxing.boxBoolean(true))) {
            return Unit.INSTANCE;
        }
        if (vI3TfJlk2 == null) {
            return Unit.INSTANCE;
        }
        AppUtilKt.zDWsfFRp("Saving Bank Verified Name", "type: " + chatUserType, "identifier: " + str3, "sbId: " + vI3TfJlk2.aXYSYCVY(), "sbName: " + vI3TfJlk2.iQPti());
        vI3TfJlk2.oZuW0(new DBUserEntry.PrimaryBankNameModel(str2));
        vI3TfJlk2.pwNLHN6(new DBUserEntry.VerifiedNameModel(str, Boxing.boxLong(com.paytm.android.chat.utils.SFMiYa.eszJ2B0a())));
        Object objPIeOLUO0 = this.eszJ2B0a.pIeOLUO0(u080f, continuation);
        return objPIeOLUO0 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPIeOLUO0 : Unit.INSTANCE;
    }
}
