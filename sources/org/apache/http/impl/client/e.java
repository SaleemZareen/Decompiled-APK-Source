package org.apache.http.impl.client;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: BasicCookieStore.java */
/* JADX INFO: loaded from: classes2.dex */
public class e implements org.apache.http.client.f, Serializable {
    private static final long serialVersionUID = -7581093305228232025L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TreeSet<org.apache.http.cookie.c> f12692f = new TreeSet<>(new org.apache.http.cookie.e());
    private final ReadWriteLock g = new ReentrantReadWriteLock();

    @Override // org.apache.http.client.f
    public List<org.apache.http.cookie.c> a() {
        this.g.readLock().lock();
        try {
            return new ArrayList(this.f12692f);
        } finally {
            this.g.readLock().unlock();
        }
    }

    @Override // org.apache.http.client.f
    public boolean b(Date date) {
        boolean z = false;
        if (date == null) {
            return false;
        }
        this.g.writeLock().lock();
        try {
            Iterator<org.apache.http.cookie.c> it = this.f12692f.iterator();
            while (it.hasNext()) {
                if (it.next().l(date)) {
                    it.remove();
                    z = true;
                }
            }
            this.g.writeLock().unlock();
            return z;
        } catch (Throwable th) {
            this.g.writeLock().unlock();
            throw th;
        }
    }

    @Override // org.apache.http.client.f
    public void c(org.apache.http.cookie.c cVar) {
        if (cVar != null) {
            this.g.writeLock().lock();
            try {
                this.f12692f.remove(cVar);
                if (!cVar.l(new Date())) {
                    this.f12692f.add(cVar);
                }
            } finally {
                this.g.writeLock().unlock();
            }
        }
    }

    public String toString() {
        this.g.readLock().lock();
        try {
            return this.f12692f.toString();
        } finally {
            this.g.readLock().unlock();
        }
    }
}
