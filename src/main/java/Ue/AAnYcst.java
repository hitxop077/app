package Ue;

import Je.JQAVH;
import android.app.Application;
import androidx.lifecycle.FsJiNjAN;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.eas_revamp.viewmodel.EasComposeVM;
import p048bf.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst implements LNd998w {
    public final p018af.LNd998w aXYSYCVY;
    public final JQAVH eLbhX59K;
    public final N1vNRFSd eszJ2B0a;
    public final p138ef.AAnYcst ivfTYNl;
    public final net.one97.paytm.moneytransfer.eas_revamp.repository.RFQ3AA8 osx7Pl0E;
    public final net.one97.paytm.moneytransfer.eas_revamp.repository.MY3jR zDWsfFRp;

    public AAnYcst(N1vNRFSd mtCollectUseCase, p018af.LNd998w mtEasUseCase, JQAVH resourceProvider, net.one97.paytm.moneytransfer.eas_revamp.repository.MY3jR cacheRepository, p138ef.AAnYcst analyticsFactory, net.one97.paytm.moneytransfer.eas_revamp.repository.RFQ3AA8 eduWidgetDataSource) {
        Intrinsics.checkNotNullParameter(mtCollectUseCase, "mtCollectUseCase");
        Intrinsics.checkNotNullParameter(mtEasUseCase, "mtEasUseCase");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(cacheRepository, "cacheRepository");
        Intrinsics.checkNotNullParameter(analyticsFactory, "analyticsFactory");
        Intrinsics.checkNotNullParameter(eduWidgetDataSource, "eduWidgetDataSource");
        this.eszJ2B0a = mtCollectUseCase;
        this.aXYSYCVY = mtEasUseCase;
        this.eLbhX59K = resourceProvider;
        this.zDWsfFRp = cacheRepository;
        this.ivfTYNl = analyticsFactory;
        this.osx7Pl0E = eduWidgetDataSource;
    }

    @Override // Ue.LNd998w
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public EasComposeVM eszJ2B0a(Application application, FsJiNjAN handle) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(handle, "handle");
        return new EasComposeVM(application, handle, this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E);
    }
}
