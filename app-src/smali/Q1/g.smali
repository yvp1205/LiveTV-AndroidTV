.class public abstract LQ1/g;
.super LK1/E;
.source "SourceFile"


# instance fields
.field public l:LQ1/b;


# virtual methods
.method public final f(Lw1/i;Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    iget-object p1, p0, LQ1/g;->l:LQ1/b;

    .line 2
    .line 3
    sget-object v0, LQ1/b;->q:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 4
    .line 5
    sget-object v0, LQ1/k;->g:LQ1/i;

    .line 6
    .line 7
    invoke-virtual {p1, p2, v0}, LQ1/b;->b(Ljava/lang/Runnable;LQ1/i;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
