package net.one97.paytm.app;

import com.aa.AnumatiStartActivity_GeneratedInjector;
import dagger.hilt.android.components.ActivityComponent;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.HiltWrapper_HiltViewModelFactory_ActivityCreatorEntryPoint;
import dagger.hilt.android.internal.managers.FragmentComponentManager;
import dagger.hilt.android.internal.managers.ViewComponentManager;
import dagger.hilt.internal.GeneratedComponent;
import net.one97.paytm.passbook.budget.presentation.views.BudgetActivity;
import net.one97.paytm.passbook.consolidatedtags.presentation.views.AliKj1I;
import net.one97.paytm.passbook.consolidatedtags.presentation.views.UserTagSummaryActivity;
import net.one97.paytm.passbook.consolidatedtags.presentation.views.UserTagSummaryV2Activity;
import net.one97.paytm.passbook.hideunhidetxn.ui.HiddenTxnHistory;
import net.one97.paytm.passbook.hideunhidetxn.ui.Jg4Z0Io9;
import net.one97.paytm.passbook.search.activity.SearchTransactionHistory;
import net.one97.paytm.passbook.tagsummary.presentation.views.CWlPQz9u;
import net.one97.paytm.passbook.tagsummary.presentation.views.TagsSummaryActivity;
import net.one97.paytm.passbook.uthdetails.PGzD6265;
import net.one97.paytm.passbook.uthdetails.TransactionDetailsV2Activity;
import net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class CJRJarvisApplication_HiltComponents$ActivityC implements AnumatiStartActivity_GeneratedInjector, ActivityComponent, DefaultViewModelFactories.ActivityEntryPoint, HiltWrapper_HiltViewModelFactory_ActivityCreatorEntryPoint, FragmentComponentManager.FragmentComponentBuilderEntryPoint, ViewComponentManager.ViewComponentBuilderEntryPoint, GeneratedComponent, net.one97.paytm.passbook.budget.presentation.views.XbU7b, net.one97.paytm.passbook.consolidatedtags.presentation.views.GU39Hcg, AliKj1I, Jg4Z0Io9, net.one97.paytm.passbook.search.activity.SFMiYa, CWlPQz9u, PGzD6265, net.one97.paytm.passbook.uthlisting.ui.view.AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public interface Builder extends ActivityComponentBuilder {
    }

    @Override // net.one97.paytm.passbook.budget.presentation.views.XbU7b
    public abstract /* synthetic */ void injectBudgetActivity(BudgetActivity budgetActivity);

    @Override // net.one97.paytm.passbook.hideunhidetxn.ui.Jg4Z0Io9
    public abstract /* synthetic */ void injectHiddenTxnHistory(HiddenTxnHistory hiddenTxnHistory);

    @Override // net.one97.paytm.passbook.search.activity.SFMiYa
    public abstract /* synthetic */ void injectSearchTransactionHistory(SearchTransactionHistory searchTransactionHistory);

    @Override // net.one97.paytm.passbook.tagsummary.presentation.views.CWlPQz9u
    public abstract /* synthetic */ void injectTagsSummaryActivity(TagsSummaryActivity tagsSummaryActivity);

    @Override // net.one97.paytm.passbook.uthdetails.PGzD6265
    public abstract /* synthetic */ void injectTransactionDetailsV2Activity(TransactionDetailsV2Activity transactionDetailsV2Activity);

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.AAnYcst
    public abstract /* synthetic */ void injectUTHBaseActivity(UTHBaseActivity uTHBaseActivity);

    @Override // net.one97.paytm.passbook.consolidatedtags.presentation.views.GU39Hcg
    public abstract /* synthetic */ void injectUserTagSummaryActivity(UserTagSummaryActivity userTagSummaryActivity);

    @Override // net.one97.paytm.passbook.consolidatedtags.presentation.views.AliKj1I
    public abstract /* synthetic */ void injectUserTagSummaryV2Activity(UserTagSummaryV2Activity userTagSummaryV2Activity);
}
