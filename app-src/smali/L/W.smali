.class public final LL/W;
.super LL/a;
.source "SourceFile"


# instance fields
.field public A:Lt/z;

.field public B:Lo/w;

.field public final q:Lt/g;

.field public final r:LE/w;

.field public final s:LA/j;

.field public final t:LB/k;

.field public final u:I

.field public final v:Z

.field public w:Z

.field public x:J

.field public y:Z

.field public z:Z


# direct methods
.method public constructor <init>(Lo/w;Lt/g;LE/w;LA/j;LB/k;IZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, LL/a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LL/W;->B:Lo/w;

    .line 5
    .line 6
    iput-object p2, p0, LL/W;->q:Lt/g;

    .line 7
    .line 8
    iput-object p3, p0, LL/W;->r:LE/w;

    .line 9
    .line 10
    iput-object p4, p0, LL/W;->s:LA/j;

    .line 11
    .line 12
    iput-object p5, p0, LL/W;->t:LB/k;

    .line 13
    .line 14
    iput p6, p0, LL/W;->u:I

    .line 15
    .line 16
    iput-boolean p7, p0, LL/W;->v:Z

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    iput-boolean p1, p0, LL/W;->w:Z

    .line 20
    .line 21
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    iput-wide p1, p0, LL/W;->x:J

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final b(LL/C;LP/e;J)LL/A;
    .locals 15

    .line 1
    iget-object v0, p0, LL/W;->q:Lt/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lt/g;->e()Lt/h;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    iget-object v0, p0, LL/W;->A:Lt/z;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v2, v0}, Lt/h;->p(Lt/z;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {p0}, LL/W;->i()Lo/w;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v0, v0, Lo/w;->b:Lo/t;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    new-instance v1, LL/U;

    .line 24
    .line 25
    move-object v3, v1

    .line 26
    iget-object v1, v0, Lo/t;->a:Landroid/net/Uri;

    .line 27
    .line 28
    iget-object v4, p0, LL/a;->p:Lw/j;

    .line 29
    .line 30
    invoke-static {v4}, Lr/k;->h(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object v4, p0, LL/W;->r:LE/w;

    .line 34
    .line 35
    iget-object v4, v4, LE/w;->k:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v4, LT/r;

    .line 38
    .line 39
    move-object v5, v3

    .line 40
    new-instance v3, LC/p;

    .line 41
    .line 42
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object v4, v3, LC/p;->j:Ljava/lang/Object;

    .line 46
    .line 47
    move-object v4, v5

    .line 48
    new-instance v5, LA/f;

    .line 49
    .line 50
    iget-object v6, p0, LL/a;->m:LA/f;

    .line 51
    .line 52
    iget-object v6, v6, LA/f;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 53
    .line 54
    const/4 v7, 0x0

    .line 55
    move-object/from16 v9, p1

    .line 56
    .line 57
    invoke-direct {v5, v6, v7, v9}, LA/f;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILL/C;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual/range {p0 .. p1}, LL/a;->a(LL/C;)LA/f;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    iget-wide v9, v0, Lo/t;->e:J

    .line 65
    .line 66
    invoke-static {v9, v10}, Lr/w;->J(J)J

    .line 67
    .line 68
    .line 69
    move-result-wide v12

    .line 70
    const/4 v14, 0x0

    .line 71
    move-object v0, v4

    .line 72
    iget-object v4, p0, LL/W;->s:LA/j;

    .line 73
    .line 74
    iget-object v6, p0, LL/W;->t:LB/k;

    .line 75
    .line 76
    iget v10, p0, LL/W;->u:I

    .line 77
    .line 78
    iget-boolean v11, p0, LL/W;->v:Z

    .line 79
    .line 80
    move-object v8, p0

    .line 81
    move-object/from16 v9, p2

    .line 82
    .line 83
    invoke-direct/range {v0 .. v14}, LL/U;-><init>(Landroid/net/Uri;Lt/h;LC/p;LA/j;LA/f;LB/k;LA/f;LL/W;LP/e;IZJLQ/a;)V

    .line 84
    .line 85
    .line 86
    return-object v0
.end method

.method public final declared-synchronized i()Lo/w;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LL/W;->B:Lo/w;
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
    .locals 2

    .line 1
    iput-object p1, p0, LL/W;->A:Lt/z;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LL/a;->p:Lw/j;

    .line 11
    .line 12
    invoke-static {v0}, Lr/k;->h(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, LL/W;->s:LA/j;

    .line 16
    .line 17
    invoke-interface {v1, p1, v0}, LA/j;->c(Landroid/os/Looper;Lw/j;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {v1}, LA/j;->b()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, LL/W;->w()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final q(LL/A;)V
    .locals 7

    .line 1
    check-cast p1, LL/U;

    .line 2
    .line 3
    iget-boolean v0, p1, LL/U;->F:Z

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-object v0, p1, LL/U;->C:[LL/b0;

    .line 9
    .line 10
    array-length v2, v0

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-ge v3, v2, :cond_1

    .line 13
    .line 14
    aget-object v4, v0, v3

    .line 15
    .line 16
    invoke-virtual {v4}, LL/b0;->g()V

    .line 17
    .line 18
    .line 19
    iget-object v5, v4, LL/b0;->h:LA/c;

    .line 20
    .line 21
    if-eqz v5, :cond_0

    .line 22
    .line 23
    iget-object v6, v4, LL/b0;->e:LA/f;

    .line 24
    .line 25
    invoke-virtual {v5, v6}, LA/c;->J(LA/f;)V

    .line 26
    .line 27
    .line 28
    iput-object v1, v4, LL/b0;->h:LA/c;

    .line 29
    .line 30
    iput-object v1, v4, LL/b0;->g:Lo/n;

    .line 31
    .line 32
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget-object v0, p1, LL/U;->u:LP/p;

    .line 36
    .line 37
    invoke-virtual {v0, p1}, LP/p;->e(LP/m;)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p1, LL/U;->z:Landroid/os/Handler;

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iput-object v1, p1, LL/U;->A:LL/z;

    .line 46
    .line 47
    const/4 v0, 0x1

    .line 48
    iput-boolean v0, p1, LL/U;->X:Z

    .line 49
    .line 50
    return-void
.end method

.method public final s()V
    .locals 1

    .line 1
    iget-object v0, p0, LL/W;->s:LA/j;

    .line 2
    .line 3
    invoke-interface {v0}, LA/j;->release()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final declared-synchronized v(Lo/w;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, LL/W;->B:Lo/w;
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
    iget-wide v1, p0, LL/W;->x:J

    .line 4
    .line 5
    iget-boolean v3, p0, LL/W;->y:Z

    .line 6
    .line 7
    iget-boolean v4, p0, LL/W;->z:Z

    .line 8
    .line 9
    invoke-virtual {p0}, LL/W;->i()Lo/w;

    .line 10
    .line 11
    .line 12
    move-result-object v5

    .line 13
    invoke-direct/range {v0 .. v5}, LL/g0;-><init>(JZZLo/w;)V

    .line 14
    .line 15
    .line 16
    iget-boolean v1, p0, LL/W;->w:Z

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    new-instance v1, LH/w;

    .line 21
    .line 22
    const/4 v2, 0x1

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

.method public final x(JZZ)V
    .locals 2

    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    cmp-long v0, p1, v0

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iget-wide p1, p0, LL/W;->x:J

    .line 11
    .line 12
    :cond_0
    iget-boolean v0, p0, LL/W;->w:Z

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    iget-wide v0, p0, LL/W;->x:J

    .line 17
    .line 18
    cmp-long v0, v0, p1

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    iget-boolean v0, p0, LL/W;->y:Z

    .line 23
    .line 24
    if-ne v0, p3, :cond_1

    .line 25
    .line 26
    iget-boolean v0, p0, LL/W;->z:Z

    .line 27
    .line 28
    if-ne v0, p4, :cond_1

    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    iput-wide p1, p0, LL/W;->x:J

    .line 32
    .line 33
    iput-boolean p3, p0, LL/W;->y:Z

    .line 34
    .line 35
    iput-boolean p4, p0, LL/W;->z:Z

    .line 36
    .line 37
    const/4 p1, 0x0

    .line 38
    iput-boolean p1, p0, LL/W;->w:Z

    .line 39
    .line 40
    invoke-virtual {p0}, LL/W;->w()V

    .line 41
    .line 42
    .line 43
    return-void
.end method
