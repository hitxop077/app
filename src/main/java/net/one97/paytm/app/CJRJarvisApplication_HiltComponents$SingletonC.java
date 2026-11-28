package net.one97.paytm.app;

import android.content.Context;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.managers.HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedComponentBuilderEntryPoint;
import dagger.hilt.android.internal.managers.ServiceComponentManager;
import dagger.hilt.components.SingletonComponent;
import dagger.hilt.internal.GeneratedComponent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class CJRJarvisApplication_HiltComponents$SingletonC implements FragmentGetContextFix.FragmentGetContextFixEntryPoint, HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedComponentBuilderEntryPoint, ServiceComponentManager.ServiceComponentBuilderEntryPoint, SingletonComponent, GeneratedComponent, SFMiYa, net.one97.paytm.passbook.syncmanager.app.MY3jR, net.one97.paytm.passbook.uthledger.data.repository.LNd998w, net.one97.paytm.passbook.uthlisting.data.repo.RFQ3AA8, net.one97.paytm.passbook.utility.VVpVRy {
    @Override // net.one97.paytm.passbook.uthlisting.data.repo.RFQ3AA8
    public abstract /* synthetic */ Context getAppContext();

    @Override // net.one97.paytm.passbook.uthlisting.data.repo.RFQ3AA8
    public abstract /* synthetic */ net.one97.paytm.passbook.uthlisting.data.source.MY3jR getLocalDataSource();

    @Override // net.one97.paytm.passbook.uthledger.data.repository.LNd998w
    public abstract /* synthetic */ net.one97.paytm.passbook.uthlisting.domain.usercase.JQAVH getMetadataUseCase();

    @Override // net.one97.paytm.passbook.utility.VVpVRy
    public abstract /* synthetic */ net.one97.paytm.passbook.ptl.domain.RFQ3AA8 getOfflineTxnStatusEventHandler();

    @Override // net.one97.paytm.passbook.utility.VVpVRy
    public abstract /* synthetic */ Bh.MY3jR getPassbookRolloutManager();

    @Override // net.one97.paytm.passbook.uthledger.data.repository.LNd998w
    public abstract /* synthetic */ p325ki.MY3jR getPaymentHistoryRepository();

    @Override // net.one97.paytm.passbook.utility.VVpVRy
    public abstract /* synthetic */ net.one97.paytm.passbook.ptl.domain.LNd998w getPpsEventHandler();

    @Override // net.one97.paytm.passbook.uthlisting.data.repo.RFQ3AA8
    public abstract /* synthetic */ net.one97.paytm.passbook.uthlisting.data.source.RFQ3AA8 getRemoteDataSource();

    @Override // net.one97.paytm.passbook.syncmanager.app.MY3jR
    public abstract /* synthetic */ net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd getUthBackgroundCacheHandler();

    @Override // net.one97.paytm.app.SFMiYa
    public abstract /* synthetic */ void injectCJRJarvisApplication(CJRJarvisApplication cJRJarvisApplication);
}
