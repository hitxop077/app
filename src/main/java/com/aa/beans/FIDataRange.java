package com.aa.beans;

import java.io.Serializable;
import java.util.Date;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class FIDataRange implements Serializable {
    private Date from;

    /* JADX INFO: renamed from: to, reason: collision with root package name */
    private Date f727to;

    public Date getFrom() {
        return this.from;
    }

    public Date getTo() {
        return this.f727to;
    }

    public void setFrom(Date date) {
        this.from = date;
    }

    public void setTo(Date date) {
        this.f727to = date;
    }
}
