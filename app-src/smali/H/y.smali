.class public final LH/y;
.super LL/a;
.source "SourceFile"


# instance fields
.field public final q:LB/k;

.field public final r:Ljava/lang/String;

.field public final s:Landroid/net/Uri;

.field public final t:Ljavax/net/SocketFactory;

.field public u:J

.field public v:Z

.field public w:Z

.field public x:Z

.field public y:Lo/w;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "media3.exoplayer.rtsp"

    .line 2
    .line 3
    invoke-static {v0}, Lo/x;->a(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>(Lo/w;LB/k;Ljavax/net/SocketFactory;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LL/a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH/y;->y:Lo/w;

    .line 5
    .line 6
    iput-object p2, p0, LH/y;->q:LB/k;

    .line 7
    .line 8
    const-string p2, "AndroidXMedia3/1.5.1"

    .line 9
    .line 10
    iput-object p2, p0, LH/y;->r:Ljava/lang/String;

    .line 11
    .line 12
    iget-object p1, p1, Lo/w;->b:Lo/t;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    iget-object p1, p1, Lo/t;->a:Landroid/net/Uri;

    .line 18
    .line 19
    iput-object p1, p0, LH/y;->s:Landroid/net/Uri;

    .line 20
    .line 21
    iput-object p3, p0, LH/y;->t:Ljavax/net/SocketFactory;

    .line 22
    .line 23
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    iput-wide p1, p0, LH/y;->u:J

    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    iput-boolean p1, p0, LH/y;->x:Z

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final b(LL/C;LP/e;J)LL/A;
    .locals 7

    .line 1
    new-instance v0, LH/v;

    .line 2
    .line 3
    new-instance v4, LA/c;

    .line 4
    .line 5
    const/16 p1, 0xc

    .line 6
    .line 7
    invoke-direct {v4, p0, p1}, LA/c;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    iget-object v5, p0, LH/y;->r:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v6, p0, LH/y;->t:Ljavax/net/SocketFactory;

    .line 13
    .line 14
    iget-object v2, p0, LH/y;->q:LB/k;

    .line 15
    .line 16
    iget-object v3, p0, LH/y;->s:Landroid/net/Uri;

    .line 17
    .line 18
    move-object v1, p2

    .line 19
    invoke-direct/range {v0 .. v6}, LH/v;-><init>(LP/e;LB/k;Landroid/net/Uri;LA/c;Ljava/lang/String;Ljavax/net/SocketFactory;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public final declared-synchronized i()Lo/w;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LH/y;->y:Lo/w;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-object v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw v0
.end method

.method public final k()V
    .locals 0

    .line 1
    return-void
.end method

.method public final o(Lt/z;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LH/y;->w()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final q(LL/A;)V
    .locals 6

    .line 1
    check-cast p1, LH/v;

    .line 2
    .line 3
    iget-object v0, p1, LH/v;->n:Ljava/util/ArrayList;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    const/4 v3, 0x1

    .line 11
    if-ge v1, v2, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, LH/u;

    .line 18
    .line 19
    iget-boolean v4, v2, LH/u;->e:Z

    .line 20
    .line 21
    if-eqz v4, :cond_0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    iget-object v4, v2, LH/u;->b:LP/p;

    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    invoke-virtual {v4, v5}, LP/p;->e(LP/m;)V

    .line 28
    .line 29
    .line 30
    iget-object v4, v2, LH/u;->c:LL/b0;

    .line 31
    .line 32
    invoke-virtual {v4}, LL/b0;->x()V

    .line 33
    .line 34
    .line 35
    iput-boolean v3, v2, LH/u;->e:Z

    .line 36
    .line 37
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iget-object v0, p1, LH/v;->m:LH/q;

    .line 41
    .line 42
    invoke-static {v0}, Lr/w;->g(Ljava/io/Closeable;)V

    .line 43
    .line 44
    .line 45
    iput-boolean v3, p1, LH/v;->A:Z

    .line 46
    .line 47
    return-void
.end method

.method public final s()V
    .locals 0

    .line 1
    return-void
.end method

.method public final declared-synchronized v(Lo/w;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, LH/y;->y:Lo/w;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public final w()V
    .locals 6

    .line 1
    new-instance v0, LL/g0;

    .line 2
    .line 3
    iget-wide v1, p0, LH/y;->u:J

    .line 4
    .line 5
    iget-boolean v3, p0, LH/y;->v:Z

    .line 6
    .line 7
    iget-boolean v4, p0, LH/y;->w:Z

    .line 8
    .line 9
    invoke-virtual {p0}, LH/y;->i()Lo/w;

    .line 10
    .line 11
    .line 12
    move-result-object v5

    .line 13
    invoke-direct/range {v0 .. v5}, LL/g0;-><init>(JZZLo/w;)V

    .line 14
    .line 15
    .line 16
    iget-boolean v1, p0, LH/y;->x:Z

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    new-instance v1, LH/w;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-direct {v1, v0, v2}, LH/w;-><init>(Lo/O;I)V

    .line 24
    .line 25
    .line 26
    move-object v0, v1

    .line 27
    :cond_0
    invoke-virtual {p0, v0}, LL/a;->p(Lo/O;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
