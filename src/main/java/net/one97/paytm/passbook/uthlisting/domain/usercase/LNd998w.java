package net.one97.paytm.passbook.uthlisting.domain.usercase;

import Jg.UthSearchFilterMetaDataModel;
import com.google.gson.JsonObject;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.utility.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class LNd998w {
    public final p325ki.MY3jR eszJ2B0a;

    public LNd998w(p325ki.MY3jR repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.eszJ2B0a = repository;
    }

    public final Object aXYSYCVY(JsonObject jsonObject, UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel, CJRCommonNetworkCall.VerticalId verticalId, Continuation continuation) {
        p325ki.MY3jR mY3jR = this.eszJ2B0a;
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        return mY3jR.oZ7qYn(jsonObject, gTMLoader.dSqtT(), gTMLoader.m7KrVcu(), uthSearchFilterMetaDataModel, verticalId, continuation);
    }

    public final Object eLbhX59K(Continuation continuation) {
        return this.eszJ2B0a.eszJ2B0a(continuation);
    }

    public final Object eszJ2B0a(JsonObject jsonObject, int i10, UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel, Continuation continuation) {
        p325ki.MY3jR mY3jR = this.eszJ2B0a;
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        return mY3jR.dUI84(jsonObject, gTMLoader.dSqtT(), gTMLoader.baBvqf(), i10, gTMLoader.m7KrVcu(), uthSearchFilterMetaDataModel, continuation);
    }
}
