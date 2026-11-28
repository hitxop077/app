package net.one97.paytm.app;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.FsJiNjAN;
import com.aa.AnumatiStartActivity;
import com.google.common.collect.GAJbYy;
import com.google.common.collect.QeEV5ji;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideApplicationFactory;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import java.util.Map;
import java.util.Set;
import net.one97.paytm.passbook.budget.presentation.viewmodel.BudgetFlowViewModel;
import net.one97.paytm.passbook.budget.presentation.views.BudgetActivity;
import net.one97.paytm.passbook.caching.db.PassbookCacheDB;
import net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModel;
import net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModelV2;
import net.one97.paytm.passbook.consolidatedtags.presentation.views.UserTagSummaryActivity;
import net.one97.paytm.passbook.consolidatedtags.presentation.views.UserTagSummaryV2Activity;
import net.one97.paytm.passbook.hideunhidetxn.ui.HiddenTxnHistory;
import net.one97.paytm.passbook.search.activity.SearchTransactionHistory;
import net.one97.paytm.passbook.search.viewmodel.SearchTransactionHistoryViewModel;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel;
import net.one97.paytm.passbook.tags.v3.domain.H8UuVVi;
import net.one97.paytm.passbook.tags.v3.domain.LksRT6;
import net.one97.paytm.passbook.tagsummary.presentation.viewmodel.TagsSummaryViewModel;
import net.one97.paytm.passbook.tagsummary.presentation.views.TagsSummaryActivity;
import net.one97.paytm.passbook.upipassbook.viewmodel.UpiPassbookViewModel;
import net.one97.paytm.passbook.uthdetails.PxxW8Q1;
import net.one97.paytm.passbook.uthdetails.TransactionDetailsV2Activity;
import net.one97.paytm.passbook.uthdetails.TransactionDetailsV2Fragment;
import net.one97.paytm.passbook.uthdetails.viewmodel.TransactionDetailsV2VM;
import net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel;
import net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseActivity;
import net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.v2.home.ui.FtRxP0tp;
import net.one97.paytm.passbook.v2.home.ui.Jg4Z0Io9;
import net.one97.paytm.passbook.v2.home.ui.PassbookAccountsViewModel;
import net.one97.paytm.passbook.v2.home.ui.PassbookHomeFragmentV2;
import net.one97.paytm.passbook.v2.home.ui.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class DaggerCJRJarvisApplication_HiltComponents_SingletonC {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class ActivityCBuilder implements CJRJarvisApplication_HiltComponents$ActivityC.Builder {
        private Activity activity;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final SingletonCImpl singletonCImpl;

        private ActivityCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ActivityComponentBuilder
        public ActivityCBuilder activity(Activity activity) {
            this.activity = (Activity) X9.HicDZW.aXYSYCVY(activity);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ActivityComponentBuilder
        public CJRJarvisApplication_HiltComponents$ActivityC build() {
            X9.HicDZW.eszJ2B0a(this.activity, Activity.class);
            return new ActivityCImpl(this.singletonCImpl, this.activityRetainedCImpl, this.activity);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class ActivityRetainedCBuilder implements CJRJarvisApplication_HiltComponents$ActivityRetainedC.Builder {
        private SavedStateHandleHolder savedStateHandleHolder;
        private final SingletonCImpl singletonCImpl;

        private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
            this.singletonCImpl = singletonCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder
        public CJRJarvisApplication_HiltComponents$ActivityRetainedC build() {
            X9.HicDZW.eszJ2B0a(this.savedStateHandleHolder, SavedStateHandleHolder.class);
            return new ActivityRetainedCImpl(this.singletonCImpl, this.savedStateHandleHolder);
        }

        @Override // dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder
        public ActivityRetainedCBuilder savedStateHandleHolder(SavedStateHandleHolder savedStateHandleHolder) {
            this.savedStateHandleHolder = (SavedStateHandleHolder) X9.HicDZW.aXYSYCVY(savedStateHandleHolder);
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class ActivityRetainedCImpl extends CJRJarvisApplication_HiltComponents$ActivityRetainedC {
        private final ActivityRetainedCImpl activityRetainedCImpl = this;
        X9.JQAVH provideActivityRetainedLifecycleProvider;
        private final SingletonCImpl singletonCImpl;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements X9.JQAVH {
            public final SingletonCImpl aXYSYCVY;
            public final ActivityRetainedCImpl eLbhX59K;
            public final int zDWsfFRp;

            public MY3jR(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, int i10) {
                this.aXYSYCVY = singletonCImpl;
                this.eLbhX59K = activityRetainedCImpl;
                this.zDWsfFRp = i10;
            }

            @Override // p134eb.MY3jR
            public Object get() {
                if (this.zDWsfFRp == 0) {
                    return ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();
                }
                throw new AssertionError(this.zDWsfFRp);
            }
        }

        public ActivityRetainedCImpl(SingletonCImpl singletonCImpl, SavedStateHandleHolder savedStateHandleHolder) {
            this.singletonCImpl = singletonCImpl;
            initialize(savedStateHandleHolder);
        }

        private void initialize(SavedStateHandleHolder savedStateHandleHolder) {
            this.provideActivityRetainedLifecycleProvider = X9.LNd998w.aXYSYCVY(new MY3jR(this.singletonCImpl, this.activityRetainedCImpl, 0));
        }

        @Override // dagger.hilt.android.internal.managers.ActivityComponentManager.ActivityComponentBuilderEntryPoint
        public ActivityComponentBuilder activityComponentBuilder() {
            return new ActivityCBuilder(this.singletonCImpl, this.activityRetainedCImpl);
        }

        @Override // dagger.hilt.android.internal.managers.ActivityRetainedComponentManager.ActivityRetainedLifecycleEntryPoint
        public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
            return (ActivityRetainedLifecycle) this.provideActivityRetainedLifecycleProvider.get();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class FragmentCBuilder implements CJRJarvisApplication_HiltComponents$FragmentC.Builder {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private Fragment fragment;
        private final SingletonCImpl singletonCImpl;

        private FragmentCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.FragmentComponentBuilder
        public CJRJarvisApplication_HiltComponents$FragmentC build() {
            X9.HicDZW.eszJ2B0a(this.fragment, Fragment.class);
            return new FragmentCImpl(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, this.fragment);
        }

        @Override // dagger.hilt.android.internal.builders.FragmentComponentBuilder
        public FragmentCBuilder fragment(Fragment fragment) {
            this.fragment = (Fragment) X9.HicDZW.aXYSYCVY(fragment);
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public Dh.MY3jR aXYSYCVY;
        public Jh.MY3jR eLbhX59K;
        public ApplicationContextModule eszJ2B0a;

        public CJRJarvisApplication_HiltComponents$SingletonC aXYSYCVY() {
            X9.HicDZW.eszJ2B0a(this.eszJ2B0a, ApplicationContextModule.class);
            if (this.aXYSYCVY == null) {
                this.aXYSYCVY = new Dh.MY3jR();
            }
            if (this.eLbhX59K == null) {
                this.eLbhX59K = new Jh.MY3jR();
            }
            return new SingletonCImpl(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }

        public MY3jR eszJ2B0a(ApplicationContextModule applicationContextModule) {
            this.eszJ2B0a = (ApplicationContextModule) X9.HicDZW.aXYSYCVY(applicationContextModule);
            return this;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class ServiceCBuilder implements CJRJarvisApplication_HiltComponents$ServiceC.Builder {
        private Service service;
        private final SingletonCImpl singletonCImpl;

        private ServiceCBuilder(SingletonCImpl singletonCImpl) {
            this.singletonCImpl = singletonCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ServiceComponentBuilder
        public CJRJarvisApplication_HiltComponents$ServiceC build() {
            X9.HicDZW.eszJ2B0a(this.service, Service.class);
            return new ServiceCImpl(this.singletonCImpl, this.service);
        }

        @Override // dagger.hilt.android.internal.builders.ServiceComponentBuilder
        public ServiceCBuilder service(Service service) {
            this.service = (Service) X9.HicDZW.aXYSYCVY(service);
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class ServiceCImpl extends CJRJarvisApplication_HiltComponents$ServiceC {
        private final ServiceCImpl serviceCImpl = this;
        private final SingletonCImpl singletonCImpl;

        public ServiceCImpl(SingletonCImpl singletonCImpl, Service service) {
            this.singletonCImpl = singletonCImpl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class ViewCBuilder implements CJRJarvisApplication_HiltComponents$ViewC.Builder {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final SingletonCImpl singletonCImpl;
        private View view;

        private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ViewComponentBuilder
        public CJRJarvisApplication_HiltComponents$ViewC build() {
            X9.HicDZW.eszJ2B0a(this.view, View.class);
            return new ViewCImpl(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, this.view);
        }

        @Override // dagger.hilt.android.internal.builders.ViewComponentBuilder
        public ViewCBuilder view(View view) {
            this.view = (View) X9.HicDZW.aXYSYCVY(view);
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class ViewCImpl extends CJRJarvisApplication_HiltComponents$ViewC {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final SingletonCImpl singletonCImpl;
        private final ViewCImpl viewCImpl = this;

        public ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, View view) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class ViewModelCBuilder implements CJRJarvisApplication_HiltComponents$ViewModelC.Builder {
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private FsJiNjAN savedStateHandle;
        private final SingletonCImpl singletonCImpl;
        private ViewModelLifecycle viewModelLifecycle;

        private ViewModelCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ViewModelComponentBuilder
        public CJRJarvisApplication_HiltComponents$ViewModelC build() {
            X9.HicDZW.eszJ2B0a(this.savedStateHandle, FsJiNjAN.class);
            X9.HicDZW.eszJ2B0a(this.viewModelLifecycle, ViewModelLifecycle.class);
            return new ViewModelCImpl(this.singletonCImpl, this.activityRetainedCImpl, new p598ti.MY3jR(), new p598ti.LNd998w(), new Nh.MY3jR(), new Vh.MY3jR(), new p021ai.MY3jR(), new p201gh.MY3jR(), new p233hi.MY3jR(), this.savedStateHandle, this.viewModelLifecycle);
        }

        @Override // dagger.hilt.android.internal.builders.ViewModelComponentBuilder
        public ViewModelCBuilder savedStateHandle(FsJiNjAN fsJiNjAN) {
            this.savedStateHandle = (FsJiNjAN) X9.HicDZW.aXYSYCVY(fsJiNjAN);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ViewModelComponentBuilder
        public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
            this.viewModelLifecycle = (ViewModelLifecycle) X9.HicDZW.aXYSYCVY(viewModelLifecycle);
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class ViewModelCImpl extends CJRJarvisApplication_HiltComponents$ViewModelC {
        private final ActivityRetainedCImpl activityRetainedCImpl;
        X9.JQAVH addOrEditTagViewModelProvider;
        X9.JQAVH budgetFlowViewModelProvider;
        private final p598ti.MY3jR fileDownloadModule;
        private final p598ti.LNd998w passbookAccountModule;
        X9.JQAVH passbookAccountsViewModelProvider;
        X9.JQAVH searchTransactionHistoryViewModelProvider;
        private final SingletonCImpl singletonCImpl;
        private final Nh.MY3jR tagModule;
        private final Vh.MY3jR tagSummaryModule;
        X9.JQAVH tagsSummaryViewModelProvider;
        private final p021ai.MY3jR transactionDetailModule;
        X9.JQAVH transactionDetailsV2VMProvider;
        X9.JQAVH uTHViewModelProvider;
        X9.JQAVH upiPassbookViewModelProvider;
        private final p201gh.MY3jR userTagSummaryModule;
        X9.JQAVH userTagSummaryViewModelProvider;
        X9.JQAVH userTagSummaryViewModelV2Provider;
        private final p233hi.MY3jR uthListingModule;
        private final ViewModelCImpl viewModelCImpl = this;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements X9.JQAVH {
            public final SingletonCImpl aXYSYCVY;
            public final ActivityRetainedCImpl eLbhX59K;
            public final int ivfTYNl;
            public final ViewModelCImpl zDWsfFRp;

            public MY3jR(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ViewModelCImpl viewModelCImpl, int i10) {
                this.aXYSYCVY = singletonCImpl;
                this.eLbhX59K = activityRetainedCImpl;
                this.zDWsfFRp = viewModelCImpl;
                this.ivfTYNl = i10;
            }

            @Override // p134eb.MY3jR
            public Object get() {
                switch (this.ivfTYNl) {
                    case 0:
                        return new AddOrEditTagViewModel(this.zDWsfFRp.transactionTagRepo(), (Qh.MY3jR) this.aXYSYCVY.tagSaveConfirmationProcessSessionProvider.get());
                    case 1:
                        return new BudgetFlowViewModel(ApplicationContextModule_ProvideContextFactory.provideContext(this.aXYSYCVY.applicationContextModule), this.zDWsfFRp.budgetRepository(), this.zDWsfFRp.getBudgetSnapshotUseCase(), this.zDWsfFRp.getAverageMonthlySpendUseCase(), Rg.AAnYcst.eszJ2B0a(), this.zDWsfFRp.budgetAnalytics());
                    case 2:
                        return new PassbookAccountsViewModel(this.zDWsfFRp.passbookAccountUseCaseCollection(), p566sh.XbU7b.eszJ2B0a());
                    case 3:
                        return new SearchTransactionHistoryViewModel(this.zDWsfFRp.paymentHistoryRepositoryImpl(), this.aXYSYCVY.getMetadataUseCase(), this.zDWsfFRp.passbookAccountUseCase(), this.zDWsfFRp.contextUseCase(), this.zDWsfFRp.paymentHistoryUseCaseCollection(), this.zDWsfFRp.audioDownloadUseCase(), p566sh.XbU7b.eszJ2B0a(), p566sh.W7Cnq5.eszJ2B0a(), p566sh.N1vNRFSd.eszJ2B0a(), ApplicationContextModule_ProvideApplicationFactory.provideApplication(this.aXYSYCVY.applicationContextModule));
                    case 4:
                        return new TagsSummaryViewModel(this.zDWsfFRp.fetchMonthListUseCase(), this.zDWsfFRp.tagSummaryRepository(), this.zDWsfFRp.transactionRepository(), this.zDWsfFRp.hideUnHideTxnUseCase(), this.zDWsfFRp.contextUseCase(), this.aXYSYCVY.getPassbookRolloutManager(), this.zDWsfFRp.getBudgetSnapshotUseCase(), ApplicationContextModule_ProvideContextFactory.provideContext(this.aXYSYCVY.applicationContextModule));
                    case 5:
                        return new TransactionDetailsV2VM(this.aXYSYCVY.getMetadataUseCase(), this.zDWsfFRp.transactionDetailsV2Repository(), p566sh.XbU7b.eszJ2B0a(), p566sh.W7Cnq5.eszJ2B0a(), p566sh.N1vNRFSd.eszJ2B0a(), ApplicationContextModule_ProvideApplicationFactory.provideApplication(this.aXYSYCVY.applicationContextModule));
                    case 6:
                        return new UTHViewModel(this.zDWsfFRp.paymentHistoryUseCaseCollection(), this.zDWsfFRp.mapperSeedingItemController(), this.aXYSYCVY.getPassbookRolloutManager(), p566sh.XbU7b.eszJ2B0a(), p566sh.W7Cnq5.eszJ2B0a(), p566sh.N1vNRFSd.eszJ2B0a(), ApplicationContextModule_ProvideApplicationFactory.provideApplication(this.aXYSYCVY.applicationContextModule));
                    case 7:
                        return new UpiPassbookViewModel(this.zDWsfFRp.pBGTMValueUseCase());
                    case 8:
                        return new UserTagSummaryViewModelV2(ApplicationContextModule_ProvideContextFactory.provideContext(this.aXYSYCVY.applicationContextModule), this.zDWsfFRp.fetchMonthListUseCase(), this.zDWsfFRp.userTagSummaryRepository(), this.zDWsfFRp.passbookAccountUseCaseCollection(), new net.one97.paytm.passbook.consolidatedtags.domain.usecase.N1vNRFSd(), this.aXYSYCVY.getPassbookRolloutManager(), this.zDWsfFRp.getBudgetSnapshotUseCase());
                    case 9:
                        return new UserTagSummaryViewModel(this.zDWsfFRp.fetchMonthListUseCase(), this.zDWsfFRp.userTagSummaryRepository());
                    default:
                        throw new AssertionError(this.ivfTYNl);
                }
            }
        }

        public ViewModelCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, p598ti.MY3jR mY3jR, p598ti.LNd998w lNd998w, Nh.MY3jR mY3jR2, Vh.MY3jR mY3jR3, p021ai.MY3jR mY3jR4, p201gh.MY3jR mY3jR5, p233hi.MY3jR mY3jR6, FsJiNjAN fsJiNjAN, ViewModelLifecycle viewModelLifecycle) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.tagModule = mY3jR2;
            this.passbookAccountModule = lNd998w;
            this.fileDownloadModule = mY3jR;
            this.uthListingModule = mY3jR6;
            this.tagSummaryModule = mY3jR3;
            this.userTagSummaryModule = mY3jR5;
            this.transactionDetailModule = mY3jR4;
            initialize(mY3jR, lNd998w, mY3jR2, mY3jR3, mY3jR4, mY3jR5, mY3jR6, fsJiNjAN, viewModelLifecycle);
        }

        private void initialize(p598ti.MY3jR mY3jR, p598ti.LNd998w lNd998w, Nh.MY3jR mY3jR2, Vh.MY3jR mY3jR3, p021ai.MY3jR mY3jR4, p201gh.MY3jR mY3jR5, p233hi.MY3jR mY3jR6, FsJiNjAN fsJiNjAN, ViewModelLifecycle viewModelLifecycle) {
            this.addOrEditTagViewModelProvider = new MY3jR(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 0);
            this.budgetFlowViewModelProvider = new MY3jR(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 1);
            this.passbookAccountsViewModelProvider = new MY3jR(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 2);
            this.searchTransactionHistoryViewModelProvider = new MY3jR(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 3);
            this.tagsSummaryViewModelProvider = new MY3jR(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 4);
            this.transactionDetailsV2VMProvider = new MY3jR(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 5);
            this.uTHViewModelProvider = new MY3jR(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 6);
            this.upiPassbookViewModelProvider = new MY3jR(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 7);
            this.userTagSummaryViewModelV2Provider = new MY3jR(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 8);
            this.userTagSummaryViewModelProvider = new MY3jR(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 9);
        }

        public net.one97.paytm.passbook.v2.home.domain.usecase.MY3jR accountFallbackUseCase() {
            return p598ti.N1vNRFSd.eszJ2B0a(this.passbookAccountModule, (Context) this.singletonCImpl.provideContextProvider.get(), (GTMLoader) this.singletonCImpl.provideGtmLoaderProvider.get(), handleAccountsDataUseCase());
        }

        public net.one97.paytm.passbook.v2.home.domain.usecase.RFQ3AA8 audioDownloadUseCase() {
            return p598ti.RFQ3AA8.eszJ2B0a(this.fileDownloadModule, fileDownloadRepo());
        }

        public Vg.MY3jR budgetAnalytics() {
            return new Vg.MY3jR(sendPulseUseCaseImpl());
        }

        public Og.MY3jR budgetRemoteDataSource() {
            return Rg.RFQ3AA8.eszJ2B0a(ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule));
        }

        public Ug.MY3jR budgetRepository() {
            return Rg.LNd998w.eszJ2B0a(budgetRemoteDataSource());
        }

        public net.one97.paytm.passbook.uthlisting.domain.usercase.MY3jR clearOfflineLocalTxnsUseCase() {
            return p233hi.AAnYcst.eszJ2B0a(this.uthListingModule, this.singletonCImpl.uthListingCacheRules());
        }

        public net.one97.paytm.passbook.v2.util.RFQ3AA8 contextUseCase() {
            return p598ti.XbU7b.eszJ2B0a(this.passbookAccountModule, ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule));
        }

        public net.one97.paytm.passbook.uthlisting.domain.usercase.AAnYcst deleteCacheUseCase() {
            return p233hi.RFQ3AA8.eszJ2B0a(this.uthListingModule, this.singletonCImpl.getPaymentHistoryRepository());
        }

        public net.one97.paytm.passbook.uthlisting.domain.usercase.RFQ3AA8 fetchCachedOfflinePendingTxnIdList() {
            return p233hi.LNd998w.eszJ2B0a(this.uthListingModule, this.singletonCImpl.uthListingCacheRules(), p566sh.XbU7b.eszJ2B0a(), ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule));
        }

        public net.one97.paytm.passbook.uthlisting.domain.usercase.LNd998w fetchCachedTxnUseCase() {
            return p233hi.N1vNRFSd.eszJ2B0a(this.uthListingModule, this.singletonCImpl.getPaymentHistoryRepository());
        }

        public net.one97.paytm.passbook.consolidatedtags.domain.usecase.MY3jR fetchMonthListUseCase() {
            return new net.one97.paytm.passbook.consolidatedtags.domain.usecase.MY3jR(this.singletonCImpl.getMetadataUseCase());
        }

        public net.one97.paytm.passbook.uthlisting.domain.usercase.XbU7b fetchMonthlySpendBarUseCase() {
            return p233hi.W7Cnq5.eszJ2B0a(this.uthListingModule, this.singletonCImpl.getPaymentHistoryRepository());
        }

        public net.one97.paytm.passbook.uthlisting.domain.usercase.W7Cnq5 fetchPaymentHistoryUseCase() {
            return p233hi.GU39Hcg.eszJ2B0a(this.uthListingModule, this.singletonCImpl.getPaymentHistoryRepository());
        }

        public net.one97.paytm.passbook.uthlisting.domain.usercase.GU39Hcg fetchReconApiUseCase() {
            return p233hi.HicDZW.eszJ2B0a(this.uthListingModule, this.singletonCImpl.getPaymentHistoryRepository());
        }

        public net.one97.paytm.passbook.uthlisting.domain.usercase.HicDZW fetchSpendSummaryUseCase() {
            return p233hi.JQAVH.eszJ2B0a(this.uthListingModule, this.singletonCImpl.getPaymentHistoryRepository());
        }

        public net.one97.paytm.passbook.v2.home.data.api.MY3jR fileDownloadRepo() {
            return p598ti.AAnYcst.eszJ2B0a(this.fileDownloadModule, ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule));
        }

        public net.one97.paytm.passbook.budget.domain.usecase.AAnYcst getAverageMonthlySpendUseCase() {
            return Rg.N1vNRFSd.eszJ2B0a(ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule));
        }

        public net.one97.paytm.passbook.budget.domain.usecase.RFQ3AA8 getBudgetSnapshotUseCase() {
            return new net.one97.paytm.passbook.budget.domain.usecase.RFQ3AA8(budgetRepository(), Rg.AAnYcst.eszJ2B0a());
        }

        @Override // dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.ViewModelFactoriesEntryPoint
        public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
            return QeEV5ji.of();
        }

        @Override // dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.ViewModelFactoriesEntryPoint
        public Map<Class<?>, p134eb.MY3jR> getHiltViewModelMap() {
            return X9.W7Cnq5.eszJ2B0a(QeEV5ji.builderWithExpectedSize(10).oZ7qYn(H8UuVVi.eszJ2B0a, this.addOrEditTagViewModelProvider).oZ7qYn(net.one97.paytm.passbook.budget.presentation.viewmodel.AAnYcst.eszJ2B0a, this.budgetFlowViewModelProvider).oZ7qYn(XR9Xco.eszJ2B0a, this.passbookAccountsViewModelProvider).oZ7qYn(net.one97.paytm.passbook.search.viewmodel.JQAVH.eszJ2B0a, this.searchTransactionHistoryViewModelProvider).oZ7qYn(net.one97.paytm.passbook.tagsummary.presentation.viewmodel.VVpVRy.eszJ2B0a, this.tagsSummaryViewModelProvider).oZ7qYn(net.one97.paytm.passbook.uthdetails.viewmodel.XbU7b.eszJ2B0a, this.transactionDetailsV2VMProvider).oZ7qYn(net.one97.paytm.passbook.uthlisting.domain.viewmodel.JmXmcSi.eszJ2B0a, this.uTHViewModelProvider).oZ7qYn(net.one97.paytm.passbook.upipassbook.viewmodel.AAnYcst.eszJ2B0a, this.upiPassbookViewModelProvider).oZ7qYn(net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.VI3TfJlk.eszJ2B0a, this.userTagSummaryViewModelV2Provider).oZ7qYn(net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.O5Z56VT6.eszJ2B0a, this.userTagSummaryViewModelProvider).eszJ2B0a());
        }

        public net.one97.paytm.passbook.v2.home.domain.usecase.N1vNRFSd handleAccountsDataUseCase() {
            return p598ti.W7Cnq5.eszJ2B0a(this.passbookAccountModule, pBGTMValueUseCase());
        }

        public net.one97.paytm.passbook.hideunhidetxn.domain.usecase.MY3jR hideUnHideTxnUseCase() {
            return p446oh.RFQ3AA8.eszJ2B0a(p446oh.AAnYcst.eszJ2B0a());
        }

        public p477pi.MY3jR mapperSeedingItemController() {
            return p233hi.Lx1jI.eszJ2B0a(this.uthListingModule, this.singletonCImpl.getPassbookRolloutManager());
        }

        public net.one97.paytm.passbook.v2.home.domain.usecase.W7Cnq5 pBGTMValueUseCase() {
            return p598ti.GU39Hcg.eszJ2B0a(this.passbookAccountModule, (GTMLoader) this.singletonCImpl.provideGtmLoaderProvider.get(), p566sh.N1vNRFSd.eszJ2B0a());
        }

        public net.one97.paytm.passbook.v2.home.data.api.RFQ3AA8 passbookAccountRemoteDataSource() {
            return p598ti.HicDZW.eszJ2B0a(this.passbookAccountModule, (Context) this.singletonCImpl.provideContextProvider.get(), contextUseCase());
        }

        public net.one97.paytm.passbook.v2.home.domain.usecase.JQAVH passbookAccountUseCase() {
            return p598ti.Bv3FS.eszJ2B0a(this.passbookAccountModule, passbookAccountsRepository(), handleAccountsDataUseCase());
        }

        public net.one97.paytm.passbook.v2.home.domain.usecase.Lx1jI passbookAccountUseCaseCollection() {
            return p598ti.Lx1jI.eszJ2B0a(this.passbookAccountModule, passbookAccountUseCase(), accountFallbackUseCase(), sendPulseUseCase(), contextUseCase(), audioDownloadUseCase());
        }

        public p567si.AAnYcst passbookAccountsRepository() {
            return p598ti.JQAVH.eszJ2B0a(this.passbookAccountModule, passbookAccountRemoteDataSource());
        }

        public net.one97.paytm.passbook.uthlisting.data.repo.MY3jR paymentHistoryRepositoryImpl() {
            return new net.one97.paytm.passbook.uthlisting.data.repo.MY3jR(this.singletonCImpl.getLocalDataSource(), p233hi.NUIvmoc.eszJ2B0a());
        }

        public net.one97.paytm.passbook.uthlisting.domain.usercase.Lx1jI paymentHistoryUseCaseCollection() {
            return p233hi.Bv3FS.eszJ2B0a(this.uthListingModule, fetchPaymentHistoryUseCase(), this.singletonCImpl.getMetadataUseCase(), p233hi.XbU7b.eszJ2B0a(this.uthListingModule), fetchReconApiUseCase(), hideUnHideTxnUseCase(), deleteCacheUseCase(), fetchSpendSummaryUseCase(), fetchMonthlySpendBarUseCase(), ppsTxnUseCase(), fetchCachedTxnUseCase(), contextUseCase(), fetchCachedOfflinePendingTxnIdList(), clearOfflineLocalTxnsUseCase());
        }

        public net.one97.paytm.passbook.uthlisting.domain.usercase.Bv3FS ppsTxnUseCase() {
            return p233hi.VVpVRy.eszJ2B0a(this.uthListingModule, this.singletonCImpl.getPaymentHistoryRepository());
        }

        public net.one97.paytm.passbook.v2.home.domain.usecase.VVpVRy sendPulseUseCase() {
            return p598ti.VVpVRy.eszJ2B0a(this.passbookAccountModule, (Context) this.singletonCImpl.provideContextProvider.get());
        }

        public net.one97.paytm.passbook.v2.home.domain.usecase.SFMiYa sendPulseUseCaseImpl() {
            return new net.one97.paytm.passbook.v2.home.domain.usecase.SFMiYa(ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule));
        }

        public Th.MY3jR tagSummaryRemoteDataSource() {
            return Vh.AAnYcst.eszJ2B0a(this.tagSummaryModule, (Context) this.singletonCImpl.provideContextProvider.get(), uTHUrlProviderImpl());
        }

        public Wh.MY3jR tagSummaryRepository() {
            return Vh.N1vNRFSd.eszJ2B0a(this.tagSummaryModule, tagSummaryRemoteDataSource());
        }

        public PxxW8Q1 transactionDetailsV2Repository() {
            return p021ai.AAnYcst.eszJ2B0a(this.transactionDetailModule, new net.one97.paytm.passbook.uthdetails.data.RFQ3AA8(), uTHDetailsLocalDataSource());
        }

        public Wh.AAnYcst transactionRepository() {
            return Vh.RFQ3AA8.eszJ2B0a(this.tagSummaryModule, transactionsRemoteDataSource());
        }

        public Oh.AAnYcst transactionTagRepo() {
            return Nh.AAnYcst.eszJ2B0a(this.tagModule, ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule));
        }

        public Th.RFQ3AA8 transactionsRemoteDataSource() {
            return Vh.LNd998w.eszJ2B0a(this.tagSummaryModule, (Context) this.singletonCImpl.provideContextProvider.get(), uTHUrlProviderImpl());
        }

        public net.one97.paytm.passbook.uthdetails.data.AAnYcst uTHDetailsLocalDataSource() {
            return new net.one97.paytm.passbook.uthdetails.data.AAnYcst(ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule), this.singletonCImpl.uthListingCacheRules());
        }

        public p140eh.MY3jR uTHUrlProviderImpl() {
            return p201gh.AAnYcst.eszJ2B0a(this.userTagSummaryModule, (GTMLoader) this.singletonCImpl.provideGtmLoaderProvider.get(), (net.one97.paytm.passbook.metadata.RFQ3AA8) this.singletonCImpl.provideMetadataObjectProvider.get());
        }

        public net.one97.paytm.passbook.consolidatedtags.data.datasource.local.MY3jR userTagSummaryLocalDataSource() {
            return p201gh.RFQ3AA8.eszJ2B0a(this.userTagSummaryModule, (Context) this.singletonCImpl.provideContextProvider.get());
        }

        public p110dh.MY3jR userTagSummaryRemoteDataSource() {
            return p201gh.LNd998w.eszJ2B0a(this.userTagSummaryModule, (Context) this.singletonCImpl.provideContextProvider.get(), uTHUrlProviderImpl());
        }

        public p232hh.MY3jR userTagSummaryRepository() {
            return p201gh.N1vNRFSd.eszJ2B0a(this.userTagSummaryModule, userTagSummaryRemoteDataSource(), userTagSummaryLocalDataSource(), (GTMLoader) this.singletonCImpl.provideGtmLoaderProvider.get());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class ViewWithFragmentCBuilder implements CJRJarvisApplication_HiltComponents$ViewWithFragmentC.Builder {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final FragmentCImpl fragmentCImpl;
        private final SingletonCImpl singletonCImpl;
        private View view;

        private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, FragmentCImpl fragmentCImpl) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
            this.fragmentCImpl = fragmentCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder
        public CJRJarvisApplication_HiltComponents$ViewWithFragmentC build() {
            X9.HicDZW.eszJ2B0a(this.view, View.class);
            return new ViewWithFragmentCImpl(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, this.fragmentCImpl, this.view);
        }

        @Override // dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder
        public ViewWithFragmentCBuilder view(View view) {
            this.view = (View) X9.HicDZW.aXYSYCVY(view);
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class ViewWithFragmentCImpl extends CJRJarvisApplication_HiltComponents$ViewWithFragmentC {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final FragmentCImpl fragmentCImpl;
        private final SingletonCImpl singletonCImpl;
        private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

        public ViewWithFragmentCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, FragmentCImpl fragmentCImpl, View view) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
            this.fragmentCImpl = fragmentCImpl;
        }
    }

    public static MY3jR eszJ2B0a() {
        return new MY3jR();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class ActivityCImpl extends CJRJarvisApplication_HiltComponents$ActivityC {
        private final ActivityCImpl activityCImpl = this;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final SingletonCImpl singletonCImpl;

        public ActivityCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, Activity activity) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
        }

        private HiddenTxnHistory injectHiddenTxnHistory2(HiddenTxnHistory hiddenTxnHistory) {
            net.one97.paytm.passbook.hideunhidetxn.ui.XR9Xco.eszJ2B0a(hiddenTxnHistory, paymentHistoryRepositoryImpl());
            net.one97.paytm.passbook.hideunhidetxn.ui.XR9Xco.eLbhX59K(hiddenTxnHistory, new net.one97.paytm.passbook.uthlisting.data.repo.Bv3FS());
            net.one97.paytm.passbook.hideunhidetxn.ui.XR9Xco.aXYSYCVY(hiddenTxnHistory, this.singletonCImpl.getPassbookRolloutManager());
            return hiddenTxnHistory;
        }

        private SearchTransactionHistory injectSearchTransactionHistory2(SearchTransactionHistory searchTransactionHistory) {
            net.one97.paytm.passbook.search.activity.U080F.eszJ2B0a(searchTransactionHistory, paymentHistoryRepositoryImpl());
            net.one97.paytm.passbook.search.activity.U080F.eLbhX59K(searchTransactionHistory, new net.one97.paytm.passbook.uthlisting.data.repo.Bv3FS());
            net.one97.paytm.passbook.search.activity.U080F.aXYSYCVY(searchTransactionHistory, this.singletonCImpl.getPassbookRolloutManager());
            return searchTransactionHistory;
        }

        @Override // dagger.hilt.android.internal.managers.FragmentComponentManager.FragmentComponentBuilderEntryPoint
        public FragmentComponentBuilder fragmentComponentBuilder() {
            return new FragmentCBuilder(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl);
        }

        @Override // dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories.ActivityEntryPoint
        public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
            return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(this.singletonCImpl, this.activityRetainedCImpl));
        }

        @Override // dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.ActivityCreatorEntryPoint
        public ViewModelComponentBuilder getViewModelComponentBuilder() {
            return new ViewModelCBuilder(this.singletonCImpl, this.activityRetainedCImpl);
        }

        @Override // dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.ActivityCreatorEntryPoint
        public Map<Class<?>, Boolean> getViewModelKeys() {
            return X9.W7Cnq5.eszJ2B0a(QeEV5ji.builderWithExpectedSize(10).oZ7qYn(LksRT6.eszJ2B0a, Boolean.valueOf(net.one97.paytm.passbook.tags.v3.domain.XR9Xco.eszJ2B0a())).oZ7qYn(net.one97.paytm.passbook.budget.presentation.viewmodel.RFQ3AA8.eszJ2B0a, Boolean.valueOf(net.one97.paytm.passbook.budget.presentation.viewmodel.MY3jR.eszJ2B0a())).oZ7qYn(net.one97.paytm.passbook.v2.home.ui.H8UuVVi.eszJ2B0a, Boolean.valueOf(Jg4Z0Io9.eszJ2B0a())).oZ7qYn(net.one97.paytm.passbook.search.viewmodel.Lx1jI.eszJ2B0a, Boolean.valueOf(net.one97.paytm.passbook.search.viewmodel.HicDZW.eszJ2B0a())).oZ7qYn(net.one97.paytm.passbook.tagsummary.presentation.viewmodel.SFMiYa.eszJ2B0a, Boolean.valueOf(net.one97.paytm.passbook.tagsummary.presentation.viewmodel.Bv3FS.eszJ2B0a())).oZ7qYn(net.one97.paytm.passbook.uthdetails.viewmodel.W7Cnq5.eszJ2B0a, Boolean.valueOf(net.one97.paytm.passbook.uthdetails.viewmodel.N1vNRFSd.eszJ2B0a())).oZ7qYn(net.one97.paytm.passbook.uthlisting.domain.viewmodel.Jg4Z0Io9.eszJ2B0a, Boolean.valueOf(net.one97.paytm.passbook.uthlisting.domain.viewmodel.AXWzg4r.eszJ2B0a())).oZ7qYn(net.one97.paytm.passbook.upipassbook.viewmodel.RFQ3AA8.eszJ2B0a, Boolean.valueOf(net.one97.paytm.passbook.upipassbook.viewmodel.MY3jR.eszJ2B0a())).oZ7qYn(net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.Gyx10a.eszJ2B0a, Boolean.valueOf(net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.U080F.eszJ2B0a())).oZ7qYn(net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AXWzg4r.eszJ2B0a, Boolean.valueOf(net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.NUIvmoc.eszJ2B0a())).eszJ2B0a());
        }

        @Override // net.one97.paytm.app.CJRJarvisApplication_HiltComponents$ActivityC, net.one97.paytm.passbook.hideunhidetxn.ui.Jg4Z0Io9
        public void injectHiddenTxnHistory(HiddenTxnHistory hiddenTxnHistory) {
            injectHiddenTxnHistory2(hiddenTxnHistory);
        }

        @Override // net.one97.paytm.app.CJRJarvisApplication_HiltComponents$ActivityC, net.one97.paytm.passbook.search.activity.SFMiYa
        public void injectSearchTransactionHistory(SearchTransactionHistory searchTransactionHistory) {
            injectSearchTransactionHistory2(searchTransactionHistory);
        }

        public net.one97.paytm.passbook.uthlisting.data.repo.MY3jR paymentHistoryRepositoryImpl() {
            return new net.one97.paytm.passbook.uthlisting.data.repo.MY3jR(this.singletonCImpl.getLocalDataSource(), p233hi.NUIvmoc.eszJ2B0a());
        }

        @Override // dagger.hilt.android.internal.managers.ViewComponentManager.ViewComponentBuilderEntryPoint
        public ViewComponentBuilder viewComponentBuilder() {
            return new ViewCBuilder(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl);
        }

        @Override // com.aa.AnumatiStartActivity_GeneratedInjector
        public void injectAnumatiStartActivity(AnumatiStartActivity anumatiStartActivity) {
        }

        @Override // net.one97.paytm.app.CJRJarvisApplication_HiltComponents$ActivityC, net.one97.paytm.passbook.budget.presentation.views.XbU7b
        public void injectBudgetActivity(BudgetActivity budgetActivity) {
        }

        @Override // net.one97.paytm.app.CJRJarvisApplication_HiltComponents$ActivityC, net.one97.paytm.passbook.tagsummary.presentation.views.CWlPQz9u
        public void injectTagsSummaryActivity(TagsSummaryActivity tagsSummaryActivity) {
        }

        @Override // net.one97.paytm.app.CJRJarvisApplication_HiltComponents$ActivityC, net.one97.paytm.passbook.uthdetails.PGzD6265
        public void injectTransactionDetailsV2Activity(TransactionDetailsV2Activity transactionDetailsV2Activity) {
        }

        @Override // net.one97.paytm.app.CJRJarvisApplication_HiltComponents$ActivityC, net.one97.paytm.passbook.uthlisting.ui.view.AAnYcst
        public void injectUTHBaseActivity(UTHBaseActivity uTHBaseActivity) {
        }

        @Override // net.one97.paytm.app.CJRJarvisApplication_HiltComponents$ActivityC, net.one97.paytm.passbook.consolidatedtags.presentation.views.GU39Hcg
        public void injectUserTagSummaryActivity(UserTagSummaryActivity userTagSummaryActivity) {
        }

        @Override // net.one97.paytm.app.CJRJarvisApplication_HiltComponents$ActivityC, net.one97.paytm.passbook.consolidatedtags.presentation.views.AliKj1I
        public void injectUserTagSummaryV2Activity(UserTagSummaryV2Activity userTagSummaryV2Activity) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class FragmentCImpl extends CJRJarvisApplication_HiltComponents$FragmentC {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final FragmentCImpl fragmentCImpl = this;
        private final SingletonCImpl singletonCImpl;

        public FragmentCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, Fragment fragment) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
        }

        private PassbookHomeFragmentV2 injectPassbookHomeFragmentV22(PassbookHomeFragmentV2 passbookHomeFragmentV2) {
            FtRxP0tp.eszJ2B0a(passbookHomeFragmentV2, this.singletonCImpl.getPassbookRolloutManager());
            return passbookHomeFragmentV2;
        }

        @Override // dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories.FragmentEntryPoint
        public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
            return this.activityCImpl.getHiltInternalFactoryFactory();
        }

        @Override // net.one97.paytm.app.CJRJarvisApplication_HiltComponents$FragmentC, net.one97.paytm.passbook.v2.home.ui.KpPYc30
        public void injectPassbookHomeFragmentV2(PassbookHomeFragmentV2 passbookHomeFragmentV2) {
            injectPassbookHomeFragmentV22(passbookHomeFragmentV2);
        }

        @Override // dagger.hilt.android.internal.managers.ViewComponentManager.ViewWithFragmentComponentBuilderEntryPoint
        public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
            return new ViewWithFragmentCBuilder(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, this.fragmentCImpl);
        }

        @Override // net.one97.paytm.app.CJRJarvisApplication_HiltComponents$FragmentC, net.one97.paytm.passbook.uthdetails.GAJbYy
        public void injectTransactionDetailsV2Fragment(TransactionDetailsV2Fragment transactionDetailsV2Fragment) {
        }

        @Override // net.one97.paytm.app.CJRJarvisApplication_HiltComponents$FragmentC, net.one97.paytm.passbook.tags.v3.Lx1jI
        public void injectTxnTagBottomSheetV3(TxnTagBottomSheetV3 txnTagBottomSheetV3) {
        }

        @Override // net.one97.paytm.app.CJRJarvisApplication_HiltComponents$FragmentC, net.one97.paytm.passbook.uthlisting.ui.view.RkdvoZ
        public void injectUTHBaseFragment(UTHBaseFragment uTHBaseFragment) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SingletonCImpl extends CJRJarvisApplication_HiltComponents$SingletonC {
        private final ApplicationContextModule applicationContextModule;
        X9.JQAVH provideContextProvider;
        X9.JQAVH provideGtmLoaderProvider;
        X9.JQAVH provideMetadataObjectProvider;
        X9.JQAVH providePassbookCacheDBProvider;
        private final Dh.MY3jR rolloutManagerModule;
        private final SingletonCImpl singletonCImpl = this;
        X9.JQAVH tagSaveConfirmationProcessSessionProvider;
        private final Jh.MY3jR uTHCacheModule;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements X9.JQAVH {
            public final SingletonCImpl aXYSYCVY;
            public final int eLbhX59K;

            public MY3jR(SingletonCImpl singletonCImpl, int i10) {
                this.aXYSYCVY = singletonCImpl;
                this.eLbhX59K = i10;
            }

            @Override // p134eb.MY3jR
            public Object get() {
                int i10 = this.eLbhX59K;
                if (i10 == 0) {
                    return p566sh.MY3jR.eszJ2B0a.zDWsfFRp((Context) this.aXYSYCVY.provideContextProvider.get());
                }
                if (i10 == 1) {
                    return p566sh.AAnYcst.eszJ2B0a(ApplicationContextModule_ProvideContextFactory.provideContext(this.aXYSYCVY.applicationContextModule));
                }
                if (i10 == 2) {
                    return new Qh.MY3jR();
                }
                if (i10 == 3) {
                    return p566sh.RFQ3AA8.eszJ2B0a();
                }
                if (i10 == 4) {
                    return p566sh.LNd998w.eszJ2B0a();
                }
                throw new AssertionError(this.eLbhX59K);
            }
        }

        public SingletonCImpl(ApplicationContextModule applicationContextModule, Dh.MY3jR mY3jR, Jh.MY3jR mY3jR2) {
            this.uTHCacheModule = mY3jR2;
            this.applicationContextModule = applicationContextModule;
            this.rolloutManagerModule = mY3jR;
            initialize(applicationContextModule, mY3jR, mY3jR2);
        }

        private void initialize(ApplicationContextModule applicationContextModule, Dh.MY3jR mY3jR, Jh.MY3jR mY3jR2) {
            this.provideContextProvider = X9.LNd998w.aXYSYCVY(new MY3jR(this.singletonCImpl, 1));
            this.providePassbookCacheDBProvider = X9.LNd998w.aXYSYCVY(new MY3jR(this.singletonCImpl, 0));
            this.tagSaveConfirmationProcessSessionProvider = X9.LNd998w.aXYSYCVY(new MY3jR(this.singletonCImpl, 2));
            this.provideGtmLoaderProvider = X9.LNd998w.aXYSYCVY(new MY3jR(this.singletonCImpl, 3));
            this.provideMetadataObjectProvider = X9.LNd998w.aXYSYCVY(new MY3jR(this.singletonCImpl, 4));
        }

        public net.one97.paytm.passbook.syncmanager.domain.MY3jR cachePaymentHistoryUseCase() {
            return Jh.AAnYcst.eszJ2B0a(this.uTHCacheModule, getPaymentHistoryRepository(), uthListingCacheRules());
        }

        public net.one97.paytm.passbook.syncmanager.domain.AAnYcst fetchPaymentHistoryBackgroundUseCase() {
            return Jh.RFQ3AA8.eszJ2B0a(this.uTHCacheModule, getPaymentHistoryRepository(), uthListingCacheRules());
        }

        @Override // net.one97.paytm.app.CJRJarvisApplication_HiltComponents$SingletonC, net.one97.paytm.passbook.uthlisting.data.repo.RFQ3AA8
        public Context getAppContext() {
            return (Context) this.provideContextProvider.get();
        }

        @Override // dagger.hilt.android.flags.FragmentGetContextFix.FragmentGetContextFixEntryPoint
        public Set<Boolean> getDisableFragmentGetContextFix() {
            return GAJbYy.of();
        }

        @Override // net.one97.paytm.app.CJRJarvisApplication_HiltComponents$SingletonC, net.one97.paytm.passbook.uthlisting.data.repo.RFQ3AA8
        public net.one97.paytm.passbook.uthlisting.data.source.MY3jR getLocalDataSource() {
            return p233hi.VI3TfJlk.eszJ2B0a(uthListingCacheRules());
        }

        @Override // net.one97.paytm.app.CJRJarvisApplication_HiltComponents$SingletonC, net.one97.paytm.passbook.uthledger.data.repository.LNd998w
        public net.one97.paytm.passbook.uthlisting.domain.usercase.JQAVH getMetadataUseCase() {
            return Jh.LNd998w.eszJ2B0a(this.uTHCacheModule, uthMetadataRepository());
        }

        @Override // net.one97.paytm.app.CJRJarvisApplication_HiltComponents$SingletonC, net.one97.paytm.passbook.utility.VVpVRy
        public net.one97.paytm.passbook.ptl.domain.RFQ3AA8 getOfflineTxnStatusEventHandler() {
            return new net.one97.paytm.passbook.ptl.domain.RFQ3AA8(p566sh.XbU7b.eszJ2B0a(), uthListingCacheRules());
        }

        @Override // net.one97.paytm.app.CJRJarvisApplication_HiltComponents$SingletonC, net.one97.paytm.passbook.utility.VVpVRy
        public Bh.MY3jR getPassbookRolloutManager() {
            return new Bh.MY3jR(passbookRolloutData());
        }

        @Override // net.one97.paytm.app.CJRJarvisApplication_HiltComponents$SingletonC, net.one97.paytm.passbook.uthledger.data.repository.LNd998w
        public p325ki.MY3jR getPaymentHistoryRepository() {
            return p233hi.U080F.eszJ2B0a(getLocalDataSource(), p233hi.NUIvmoc.eszJ2B0a());
        }

        @Override // net.one97.paytm.app.CJRJarvisApplication_HiltComponents$SingletonC, net.one97.paytm.passbook.utility.VVpVRy
        public net.one97.paytm.passbook.ptl.domain.LNd998w getPpsEventHandler() {
            return new net.one97.paytm.passbook.ptl.domain.LNd998w(p566sh.XbU7b.eszJ2B0a(), uthListingCacheRules());
        }

        @Override // net.one97.paytm.app.CJRJarvisApplication_HiltComponents$SingletonC, net.one97.paytm.passbook.uthlisting.data.repo.RFQ3AA8
        public net.one97.paytm.passbook.uthlisting.data.source.RFQ3AA8 getRemoteDataSource() {
            return p233hi.NUIvmoc.eszJ2B0a();
        }

        @Override // net.one97.paytm.app.CJRJarvisApplication_HiltComponents$SingletonC, net.one97.paytm.passbook.syncmanager.app.MY3jR
        public net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd getUthBackgroundCacheHandler() {
            return new net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd(fetchPaymentHistoryBackgroundUseCase(), cachePaymentHistoryUseCase(), getMetadataUseCase(), p566sh.XbU7b.eszJ2B0a(), (Context) this.provideContextProvider.get());
        }

        public Eh.MY3jR passbookRolloutData() {
            return Dh.AAnYcst.eszJ2B0a(this.rolloutManagerModule, new Ch.MY3jR());
        }

        @Override // dagger.hilt.android.internal.managers.ActivityRetainedComponentManager.ActivityRetainedComponentBuilderEntryPoint
        public ActivityRetainedComponentBuilder retainedComponentBuilder() {
            return new ActivityRetainedCBuilder(this.singletonCImpl);
        }

        @Override // dagger.hilt.android.internal.managers.ServiceComponentManager.ServiceComponentBuilderEntryPoint
        public ServiceComponentBuilder serviceComponentBuilder() {
            return new ServiceCBuilder(this.singletonCImpl);
        }

        public net.one97.paytm.passbook.caching.db.uthListing.AAnYcst uthListingCacheRules() {
            return new net.one97.paytm.passbook.caching.db.uthListing.AAnYcst((PassbookCacheDB) this.providePassbookCacheDBProvider.get());
        }

        public p325ki.AAnYcst uthMetadataRepository() {
            return p233hi.Gyx10a.eszJ2B0a(new net.one97.paytm.passbook.uthlisting.data.repo.Bv3FS());
        }

        @Override // net.one97.paytm.app.CJRJarvisApplication_HiltComponents$SingletonC, net.one97.paytm.app.SFMiYa
        public void injectCJRJarvisApplication(CJRJarvisApplication cJRJarvisApplication) {
        }
    }
}
