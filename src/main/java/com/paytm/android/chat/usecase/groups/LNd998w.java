package com.paytm.android.chat.usecase.groups;

import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w implements N1vNRFSd {
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eszJ2B0a;

    public LNd998w(com.paytm.android.chat.data.repository.RFQ3AA8 repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.eszJ2B0a = repository;
    }

    @Override // com.paytm.android.chat.usecase.groups.N1vNRFSd
    public Object eszJ2B0a(String str, LinkedHashMap linkedHashMap, Continuation continuation) {
        p309k2.AAnYcst aAnYcst = new p309k2.AAnYcst();
        aAnYcst.setOperation("ADD");
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            p309k2.LNd998w lNd998w = new p309k2.LNd998w();
            lNd998w.setIdentifier(((com.paytm.android.chat.contact.XbU7b) entry.getValue()).getPhnNo());
            lNd998w.setName(((com.paytm.android.chat.contact.XbU7b) entry.getValue()).getName());
            lNd998w.setType("MOBILE_NUMBER");
            arrayList.add(lNd998w);
        }
        aAnYcst.setParticipants(arrayList);
        return this.eszJ2B0a.oZ7qYn(str, aAnYcst, CJRCommonNetworkCall.UserFacing.USER_FACING, "ChatProfile", continuation);
    }
}
