package p598ti;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.UjGBKKw;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.v2.home.domain.usecase.Bv3FS;
import net.one97.paytm.passbook.v2.home.domain.usecase.JQAVH;
import net.one97.paytm.passbook.v2.home.domain.usecase.Lx1jI;
import net.one97.paytm.passbook.v2.home.domain.usecase.MY3jR;
import net.one97.paytm.passbook.v2.home.domain.usecase.N1vNRFSd;
import net.one97.paytm.passbook.v2.home.domain.usecase.PBGTMValueUseCaseImpl;
import net.one97.paytm.passbook.v2.home.domain.usecase.SFMiYa;
import net.one97.paytm.passbook.v2.home.domain.usecase.VVpVRy;
import net.one97.paytm.passbook.v2.home.domain.usecase.W7Cnq5;
import net.one97.paytm.passbook.v2.home.domain.usecase.XbU7b;
import net.one97.paytm.passbook.v2.util.RFQ3AA8;
import p567si.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w {
    public final RFQ3AA8 aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new net.one97.paytm.passbook.v2.util.LNd998w(context);
    }

    public final JQAVH dUI84(AAnYcst repository, N1vNRFSd handler) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(handler, "handler");
        return new Bv3FS(repository, handler);
    }

    public final N1vNRFSd eLbhX59K(W7Cnq5 gtmValueUseCase) {
        Intrinsics.checkNotNullParameter(gtmValueUseCase, "gtmValueUseCase");
        return new XbU7b(gtmValueUseCase);
    }

    public final MY3jR eszJ2B0a(Context appContext, GTMLoader gtm, N1vNRFSd handleAccountsDataUseCase) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(gtm, "gtm");
        Intrinsics.checkNotNullParameter(handleAccountsDataUseCase, "handleAccountsDataUseCase");
        return new net.one97.paytm.passbook.v2.home.domain.usecase.AAnYcst(appContext, gtm, handleAccountsDataUseCase);
    }

    public final net.one97.paytm.passbook.v2.home.data.api.RFQ3AA8 ivfTYNl(Context appContext, RFQ3AA8 stringProvider) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        return new net.one97.paytm.passbook.v2.home.data.api.LNd998w(stringProvider, appContext);
    }

    public final Lx1jI oZ7qYn(JQAVH passbookAccountUseCase, MY3jR accountFallbackUseCase, VVpVRy sendPulseUseCase, RFQ3AA8 contextUseCase, net.one97.paytm.passbook.v2.home.domain.usecase.RFQ3AA8 audioDownloadUseCase) {
        Intrinsics.checkNotNullParameter(passbookAccountUseCase, "passbookAccountUseCase");
        Intrinsics.checkNotNullParameter(accountFallbackUseCase, "accountFallbackUseCase");
        Intrinsics.checkNotNullParameter(sendPulseUseCase, "sendPulseUseCase");
        Intrinsics.checkNotNullParameter(contextUseCase, "contextUseCase");
        Intrinsics.checkNotNullParameter(audioDownloadUseCase, "audioDownloadUseCase");
        return new Lx1jI(passbookAccountUseCase, accountFallbackUseCase, sendPulseUseCase, contextUseCase, audioDownloadUseCase);
    }

    public final AAnYcst osx7Pl0E(net.one97.paytm.passbook.v2.home.data.api.RFQ3AA8 remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        return new p567si.MY3jR(remoteDataSource);
    }

    public final VVpVRy rjljd6i(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return new SFMiYa(appContext);
    }

    public final W7Cnq5 zDWsfFRp(GTMLoader gtm, UjGBKKw defaultDispatcher) {
        Intrinsics.checkNotNullParameter(gtm, "gtm");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        return new PBGTMValueUseCaseImpl(gtm, defaultDispatcher);
    }
}
