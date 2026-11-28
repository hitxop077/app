package net.one97.paytm.vipcashback.kmp.viewmodel;

import androidx.lifecycle.Q5YIo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.vipcashback.kmp.repository.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR&\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000e¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/vipcashback/kmp/viewmodel/ProcessViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/vipcashback/kmp/repository/RFQ3AA8;", "repository", "<init>", "(Lnet/one97/paytm/vipcashback/kmp/repository/RFQ3AA8;)V", "", "onCleared", "()V", "njNibPNp", "Lnet/one97/paytm/vipcashback/kmp/repository/RFQ3AA8;", "", "", "vo5p9AUA", "Ljava/util/Map;", "mapOfTxnWithRequestId", "", "", "gmzPK", "hashMapTxnWithScratchCardData", "zYD7SXW6", "MY3jR", "cashback-multiplatform"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProcessViewModel extends Q5YIo {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Map hashMapTxnWithScratchCardData;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final RFQ3AA8 repository;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Map mapOfTxnWithRequestId;

    public ProcessViewModel(RFQ3AA8 repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
        this.mapOfTxnWithRequestId = new LinkedHashMap();
        this.hashMapTxnWithScratchCardData = new LinkedHashMap();
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        super.onCleared();
        this.mapOfTxnWithRequestId.clear();
    }
}
