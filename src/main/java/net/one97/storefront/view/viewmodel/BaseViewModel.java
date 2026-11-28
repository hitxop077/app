package net.one97.storefront.view.viewmodel;

import android.app.Application;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import net.one97.storefront.common.RedirectorModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class BaseViewModel extends AndroidViewModel {
    public static final String KEY_RATING_MODEL = "rating_model";
    public static final String KEY_REVIEW_MODEL = "review_model";
    private AfGFIA redirectManager;
    private SingleEventLiveData<RedirectorModel> redirector;

    public BaseViewModel(Application application) {
        super(application);
        this.redirectManager = new AfGFIA();
        SingleEventLiveData<RedirectorModel> singleEventLiveData = new SingleEventLiveData<>();
        this.redirector = singleEventLiveData;
        singleEventLiveData.addSource(this.redirectManager, new RNKsLmd() { // from class: net.one97.storefront.view.viewmodel.MY3jR
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.lambda$new$0((RedirectorModel) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(RedirectorModel redirectorModel) {
        this.redirector.setValue(redirectorModel);
    }

    public void redirect(RedirectorModel redirectorModel) {
        this.redirectManager.setValue(redirectorModel);
    }

    public void setRedirectorObserver(RkdvoZ rkdvoZ, RNKsLmd rNKsLmd) {
        this.redirector.observe(rkdvoZ, rNKsLmd);
    }

    public void removeObserver(RkdvoZ rkdvoZ) {
    }
}
