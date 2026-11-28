package net.one97.paytm.common.entity.inbox.news;

import com.paytm.network.model.IJRPaytmDataModel;
import java.util.LinkedList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class NewsFeedModel extends IJRPaytmDataModel {
    private LinkedList<Object> deletedContent = null;
    private LinkedList<Feed> feed;
    private String layoutType;

    public LinkedList<Object> getDeletedContent() {
        return this.deletedContent;
    }

    public LinkedList<Feed> getFeed() {
        return this.feed;
    }

    public String getLayoutType() {
        return this.layoutType;
    }

    public void setDeletedContent(LinkedList<Object> linkedList) {
        this.deletedContent = linkedList;
    }

    public void setFeed(LinkedList<Feed> linkedList) {
        this.feed = linkedList;
    }

    public void setLayoutType(String str) {
        this.layoutType = str;
    }
}
