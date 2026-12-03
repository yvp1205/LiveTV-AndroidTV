.class public final LP/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP/q;


# static fields
.field public static final m:LA0/g;

.field public static final n:LA0/g;

.field public static final o:LA0/g;


# instance fields
.field public final j:LQ/a;

.field public k:LP/k;

.field public l:Ljava/io/IOException;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, LA0/g;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    invoke-direct {v0, v2, v3, v4, v1}, LA0/g;-><init>(IJZ)V

    .line 11
    .line 12
    .line 13
    sput-object v0, LP/p;->m:LA0/g;

    .line 14
    .line 15
    new-instance v0, LA0/g;

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    invoke-direct {v0, v1, v3, v4, v2}, LA0/g;-><init>(IJZ)V

    .line 19
    .line 20
    .line 21
    sput-object v0, LP/p;->n:LA0/g;

    .line 22
    .line 23
    new-instance v0, LA0/g;

    .line 24
    .line 25
    const/4 v1, 0x3

    .line 26
    invoke-direct {v0, v1, v3, v4, v2}, LA0/g;-><init>(IJZ)V

    .line 27
    .line 28
    .line 29
    sput-object v0, LP/p;->o:LA0/g;

    .line 30
    .line 31
    return-void
.end method

.method public constructor <init>(LQ/a;)V
    .locals 0

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    iput-object p1, p0, LP/p;->j:LQ/a;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "ExoPlayer:Loader:"

    .line 2
    invoke-static {v0, p1}, LB/z;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 3
    sget v0, Lr/w;->a:I

    .line 4
    new-instance v0, Lr/v;

    invoke-direct {v0, p1}, Lr/v;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    .line 5
    new-instance v0, LA0/a;

    const/16 v1, 0xb

    invoke-direct {v0, v1}, LA0/a;-><init>(I)V

    .line 6
    new-instance v1, LQ/a;

    invoke-direct {v1, p1, v0}, LQ/a;-><init>(Ljava/util/concurrent/ExecutorService;LA0/a;)V

    .line 7
    invoke-direct {p0, v1}, LP/p;-><init>(LQ/a;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget-object v0, p0, LP/p;->l:Ljava/io/IOException;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, LP/p;->k:LP/k;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget v1, v0, LP/k;->j:I

    .line 10
    .line 11
    iget-object v2, v0, LP/k;->n:Ljava/io/IOException;

    .line 12
    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    iget v0, v0, LP/k;->o:I

    .line 16
    .line 17
    if-gt v0, v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    throw v2

    .line 21
    :cond_1
    :goto_0
    return-void

    .line 22
    :cond_2
    throw v0
.end method

.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, LP/p;->k:LP/k;

    .line 2
    .line 3
    invoke-static {v0}, Lr/k;->h(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, LP/k;->a(Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final c()Z
    .locals 1

    .line 1
    iget-object v0, p0, LP/p;->l:Ljava/io/IOException;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final d()Z
    .locals 1

    .line 1
    iget-object v0, p0, LP/p;->k:LP/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final e(LP/m;)V
    .locals 2

    .line 1
    iget-object v0, p0, LP/p;->k:LP/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, LP/k;->a(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, LP/p;->j:LQ/a;

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    new-instance v1, LP/n;

    .line 14
    .line 15
    invoke-direct {v1, p1}, LP/n;-><init>(LP/m;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, LQ/a;->execute(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    iget-object p1, v0, LQ/a;->k:LA0/a;

    .line 22
    .line 23
    iget-object v0, v0, LQ/a;->j:Ljava/util/concurrent/Executor;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, LA0/a;->accept(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final f(LP/l;LP/j;I)J
    .locals 9

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v2

    .line 5
    invoke-static {v2}, Lr/k;->h(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    const/4 v8, 0x0

    .line 9
    iput-object v8, p0, LP/p;->l:Ljava/io/IOException;

    .line 10
    .line 11
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 12
    .line 13
    .line 14
    move-result-wide v6

    .line 15
    new-instance v0, LP/k;

    .line 16
    .line 17
    move-object v1, p0

    .line 18
    move-object v3, p1

    .line 19
    move-object v4, p2

    .line 20
    move v5, p3

    .line 21
    invoke-direct/range {v0 .. v7}, LP/k;-><init>(LP/p;Landroid/os/Looper;LP/l;LP/j;IJ)V

    .line 22
    .line 23
    .line 24
    iget-object p1, v1, LP/p;->k:LP/k;

    .line 25
    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p1, 0x0

    .line 31
    :goto_0
    invoke-static {p1}, Lr/k;->g(Z)V

    .line 32
    .line 33
    .line 34
    iput-object v0, v1, LP/p;->k:LP/k;

    .line 35
    .line 36
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 37
    .line 38
    .line 39
    iget-object p1, v0, LP/k;->m:LP/j;

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    iput-object v8, v0, LP/k;->n:Ljava/io/IOException;

    .line 45
    .line 46
    iget-object p1, v1, LP/p;->k:LP/k;

    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    iget-object p2, v1, LP/p;->j:LQ/a;

    .line 52
    .line 53
    invoke-virtual {p2, p1}, LQ/a;->execute(Ljava/lang/Runnable;)V

    .line 54
    .line 55
    .line 56
    return-wide v6
.end method
