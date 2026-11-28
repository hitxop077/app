package com.paytm.android.chat.usecase;

import com.paytm.network.CJRCommonNetworkCall;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst implements LNd998w {
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eszJ2B0a;

    public AAnYcst(com.paytm.android.chat.data.repository.RFQ3AA8 repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.eszJ2B0a = repository;
    }

    @Override // com.paytm.android.chat.usecase.LNd998w
    public Object eszJ2B0a(MY3jR mY3jR, String str, String str2, String str3, String str4, List list, CJRCommonNetworkCall.UserFacing userFacing, Continuation continuation) {
        p309k2.AAnYcst aAnYcst = new p309k2.AAnYcst();
        aAnYcst.setOperation(mY3jR.getOperation());
        if (!StringsKt.isBlank(str3)) {
            aAnYcst.setName(str3);
        }
        if (list != null) {
            aAnYcst.setParticipants(list);
        }
        if (!StringsKt.isBlank(str4)) {
            aAnYcst.setInviteUrl(str4);
        }
        return this.eszJ2B0a.nyeBEo(str, aAnYcst, userFacing, str2, continuation);
    }
}
