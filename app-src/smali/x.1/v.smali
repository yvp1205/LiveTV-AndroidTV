.class public final Lx/v;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final j0:Ljava/lang/Object;

.field public static k0:Ljava/util/concurrent/ScheduledExecutorService;

.field public static l0:I


# instance fields
.field public A:Lx/q;

.field public B:Lx/q;

.field public C:Lo/F;

.field public D:Z

.field public E:Ljava/nio/ByteBuffer;

.field public F:I

.field public G:J

.field public H:J

.field public I:J

.field public J:J

.field public K:I

.field public L:Z

.field public M:Z

.field public N:J

.field public O:F

.field public P:Ljava/nio/ByteBuffer;

.field public Q:I

.field public R:Ljava/nio/ByteBuffer;

.field public S:Z

.field public T:Z

.field public U:Z

.field public V:Z

.field public W:Z

.field public X:I

.field public Y:Lo/d;

.field public Z:Le1/b;

.field public final a:Landroid/content/Context;

.field public a0:Z

.field public final b:LC/p;

.field public b0:J

.field public final c:Lx/o;

.field public c0:J

.field public final d:Lx/C;

.field public d0:Z

.field public final e:LS0/Z;

.field public e0:Z

.field public final f:LS0/Z;

.field public f0:Landroid/os/Looper;

.field public final g:Lx/n;

.field public g0:J

.field public final h:Ljava/util/ArrayDeque;

.field public h0:J

.field public final i:Z

.field public i0:Landroid/os/Handler;

.field public j:I

.field public k:LC/p;

.field public final l:Lx/s;

.field public final m:Lx/s;

.field public final n:Lx/w;

.field public final o:Ll1/n;

.field public final p:Lx/w;

.field public q:Lw/j;

.field public r:Lx/x;

.field public s:Lx/p;

.field public t:Lx/p;

.field public u:Lp/a;

.field public v:Landroid/media/AudioTrack;

.field public w:Lx/b;

.field public x:Lx/e;

.field public y:LC/p;

.field public z:Lo/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lx/v;->j0:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(LR/j;)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, LR/j;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object v0, p0, Lx/v;->a:Landroid/content/Context;

    .line 7
    .line 8
    sget-object v1, Lo/c;->c:Lo/c;

    .line 9
    .line 10
    iput-object v1, p0, Lx/v;->z:Lo/c;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    sget-object v2, Lx/b;->c:Lx/b;

    .line 15
    .line 16
    sget v2, Lr/w;->a:I

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-static {v0, v1, v2}, Lx/b;->c(Landroid/content/Context;Lo/c;Le1/b;)Lx/b;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, p1, LR/j;->c:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Lx/b;

    .line 27
    .line 28
    :goto_0
    iput-object v0, p0, Lx/v;->w:Lx/b;

    .line 29
    .line 30
    iget-object v0, p1, LR/j;->d:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v0, LC/p;

    .line 33
    .line 34
    iput-object v0, p0, Lx/v;->b:LC/p;

    .line 35
    .line 36
    sget v0, Lr/w;->a:I

    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    iput-boolean v0, p0, Lx/v;->i:Z

    .line 40
    .line 41
    iput v0, p0, Lx/v;->j:I

    .line 42
    .line 43
    iget-object v1, p1, LR/j;->e:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v1, Lx/w;

    .line 46
    .line 47
    iput-object v1, p0, Lx/v;->n:Lx/w;

    .line 48
    .line 49
    iget-object v1, p1, LR/j;->g:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v1, Ll1/n;

    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    iput-object v1, p0, Lx/v;->o:Ll1/n;

    .line 57
    .line 58
    new-instance v1, Lx/n;

    .line 59
    .line 60
    new-instance v2, Le1/b;

    .line 61
    .line 62
    const/16 v3, 0x1d

    .line 63
    .line 64
    invoke-direct {v2, p0, v3}, Le1/b;-><init>(Ljava/lang/Object;I)V

    .line 65
    .line 66
    .line 67
    invoke-direct {v1, v2}, Lx/n;-><init>(Le1/b;)V

    .line 68
    .line 69
    .line 70
    iput-object v1, p0, Lx/v;->g:Lx/n;

    .line 71
    .line 72
    new-instance v1, Lx/o;

    .line 73
    .line 74
    invoke-direct {v1}, Lp/e;-><init>()V

    .line 75
    .line 76
    .line 77
    iput-object v1, p0, Lx/v;->c:Lx/o;

    .line 78
    .line 79
    new-instance v2, Lx/C;

    .line 80
    .line 81
    invoke-direct {v2}, Lp/e;-><init>()V

    .line 82
    .line 83
    .line 84
    sget-object v3, Lr/w;->f:[B

    .line 85
    .line 86
    iput-object v3, v2, Lx/C;->m:[B

    .line 87
    .line 88
    iput-object v2, p0, Lx/v;->d:Lx/C;

    .line 89
    .line 90
    new-instance v3, Lp/h;

    .line 91
    .line 92
    invoke-direct {v3}, Lp/e;-><init>()V

    .line 93
    .line 94
    .line 95
    sget-object v4, LS0/I;->k:LS0/G;

    .line 96
    .line 97
    filled-new-array {v3, v1, v2}, [Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    const/4 v2, 0x3

    .line 102
    invoke-static {v2, v1}, LS0/r;->b(I[Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    invoke-static {v2, v1}, LS0/I;->h(I[Ljava/lang/Object;)LS0/Z;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    iput-object v1, p0, Lx/v;->e:LS0/Z;

    .line 110
    .line 111
    new-instance v1, Lx/B;

    .line 112
    .line 113
    invoke-direct {v1}, Lp/e;-><init>()V

    .line 114
    .line 115
    .line 116
    invoke-static {v1}, LS0/I;->n(Ljava/lang/Object;)LS0/Z;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    iput-object v1, p0, Lx/v;->f:LS0/Z;

    .line 121
    .line 122
    const/high16 v1, 0x3f800000    # 1.0f

    .line 123
    .line 124
    iput v1, p0, Lx/v;->O:F

    .line 125
    .line 126
    iput v0, p0, Lx/v;->X:I

    .line 127
    .line 128
    new-instance v1, Lo/d;

    .line 129
    .line 130
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 131
    .line 132
    .line 133
    iput-object v1, p0, Lx/v;->Y:Lo/d;

    .line 134
    .line 135
    new-instance v2, Lx/q;

    .line 136
    .line 137
    sget-object v3, Lo/F;->d:Lo/F;

    .line 138
    .line 139
    const-wide/16 v4, 0x0

    .line 140
    .line 141
    const-wide/16 v6, 0x0

    .line 142
    .line 143
    invoke-direct/range {v2 .. v7}, Lx/q;-><init>(Lo/F;JJ)V

    .line 144
    .line 145
    .line 146
    iput-object v2, p0, Lx/v;->B:Lx/q;

    .line 147
    .line 148
    iput-object v3, p0, Lx/v;->C:Lo/F;

    .line 149
    .line 150
    iput-boolean v0, p0, Lx/v;->D:Z

    .line 151
    .line 152
    new-instance v0, Ljava/util/ArrayDeque;

    .line 153
    .line 154
    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    .line 155
    .line 156
    .line 157
    iput-object v0, p0, Lx/v;->h:Ljava/util/ArrayDeque;

    .line 158
    .line 159
    new-instance v0, Lx/s;

    .line 160
    .line 161
    invoke-direct {v0}, Lx/s;-><init>()V

    .line 162
    .line 163
    .line 164
    iput-object v0, p0, Lx/v;->l:Lx/s;

    .line 165
    .line 166
    new-instance v0, Lx/s;

    .line 167
    .line 168
    invoke-direct {v0}, Lx/s;-><init>()V

    .line 169
    .line 170
    .line 171
    iput-object v0, p0, Lx/v;->m:Lx/s;

    .line 172
    .line 173
    iget-object p1, p1, LR/j;->f:Ljava/lang/Object;

    .line 174
    .line 175
    check-cast p1, Lx/w;

    .line 176
    .line 177
    iput-object p1, p0, Lx/v;->p:Lx/w;

    .line 178
    .line 179
    return-void
.end method

.method public static p(Landroid/media/AudioTrack;)Z
    .locals 2

    .line 1
    sget v0, Lr/w;->a:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lio/flutter/plugin/platform/o;->s(Landroid/media/AudioTrack;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method


# virtual methods
.method public final a(J)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lx/v;->x()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lx/v;->b:LC/p;

    .line 6
    .line 7
    if-nez v0, :cond_3

    .line 8
    .line 9
    iget-boolean v0, p0, Lx/v;->a0:Z

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lx/v;->t:Lx/p;

    .line 14
    .line 15
    iget v2, v0, Lx/p;->c:I

    .line 16
    .line 17
    if-nez v2, :cond_1

    .line 18
    .line 19
    iget-object v0, v0, Lx/p;->a:Lo/n;

    .line 20
    .line 21
    iget v0, v0, Lo/n;->E:I

    .line 22
    .line 23
    iget-object v0, p0, Lx/v;->C:Lo/F;

    .line 24
    .line 25
    iget-object v2, v1, LC/p;->l:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v2, Lp/g;

    .line 28
    .line 29
    iget v3, v0, Lo/F;->a:F

    .line 30
    .line 31
    iget v4, v2, Lp/g;->c:F

    .line 32
    .line 33
    cmpl-float v4, v4, v3

    .line 34
    .line 35
    const/4 v5, 0x1

    .line 36
    if-eqz v4, :cond_0

    .line 37
    .line 38
    iput v3, v2, Lp/g;->c:F

    .line 39
    .line 40
    iput-boolean v5, v2, Lp/g;->i:Z

    .line 41
    .line 42
    :cond_0
    iget v3, v0, Lo/F;->b:F

    .line 43
    .line 44
    iget v4, v2, Lp/g;->d:F

    .line 45
    .line 46
    cmpl-float v4, v4, v3

    .line 47
    .line 48
    if-eqz v4, :cond_2

    .line 49
    .line 50
    iput v3, v2, Lp/g;->d:F

    .line 51
    .line 52
    iput-boolean v5, v2, Lp/g;->i:Z

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    sget-object v0, Lo/F;->d:Lo/F;

    .line 56
    .line 57
    :cond_2
    :goto_0
    iput-object v0, p0, Lx/v;->C:Lo/F;

    .line 58
    .line 59
    :goto_1
    move-object v3, v0

    .line 60
    goto :goto_2

    .line 61
    :cond_3
    sget-object v0, Lo/F;->d:Lo/F;

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :goto_2
    iget-boolean v0, p0, Lx/v;->a0:Z

    .line 65
    .line 66
    if-nez v0, :cond_4

    .line 67
    .line 68
    iget-object v0, p0, Lx/v;->t:Lx/p;

    .line 69
    .line 70
    iget v2, v0, Lx/p;->c:I

    .line 71
    .line 72
    if-nez v2, :cond_4

    .line 73
    .line 74
    iget-object v0, v0, Lx/p;->a:Lo/n;

    .line 75
    .line 76
    iget v0, v0, Lo/n;->E:I

    .line 77
    .line 78
    iget-boolean v0, p0, Lx/v;->D:Z

    .line 79
    .line 80
    iget-object v1, v1, LC/p;->k:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v1, Lx/A;

    .line 83
    .line 84
    iput-boolean v0, v1, Lx/A;->o:Z

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_4
    const/4 v0, 0x0

    .line 88
    :goto_3
    iput-boolean v0, p0, Lx/v;->D:Z

    .line 89
    .line 90
    new-instance v2, Lx/q;

    .line 91
    .line 92
    const-wide/16 v0, 0x0

    .line 93
    .line 94
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 95
    .line 96
    .line 97
    move-result-wide v4

    .line 98
    iget-object p1, p0, Lx/v;->t:Lx/p;

    .line 99
    .line 100
    invoke-virtual {p0}, Lx/v;->k()J

    .line 101
    .line 102
    .line 103
    move-result-wide v0

    .line 104
    iget p1, p1, Lx/p;->e:I

    .line 105
    .line 106
    invoke-static {v0, v1, p1}, Lr/w;->P(JI)J

    .line 107
    .line 108
    .line 109
    move-result-wide v6

    .line 110
    invoke-direct/range {v2 .. v7}, Lx/q;-><init>(Lo/F;JJ)V

    .line 111
    .line 112
    .line 113
    iget-object p1, p0, Lx/v;->h:Ljava/util/ArrayDeque;

    .line 114
    .line 115
    invoke-virtual {p1, v2}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    iget-object p1, p0, Lx/v;->t:Lx/p;

    .line 119
    .line 120
    iget-object p1, p1, Lx/p;->i:Lp/a;

    .line 121
    .line 122
    iput-object p1, p0, Lx/v;->u:Lp/a;

    .line 123
    .line 124
    invoke-virtual {p1}, Lp/a;->a()V

    .line 125
    .line 126
    .line 127
    iget-object p1, p0, Lx/v;->r:Lx/x;

    .line 128
    .line 129
    if-eqz p1, :cond_5

    .line 130
    .line 131
    iget-boolean p2, p0, Lx/v;->D:Z

    .line 132
    .line 133
    iget-object p1, p1, Lx/x;->j:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast p1, Lx/y;

    .line 136
    .line 137
    iget-object p1, p1, Lx/y;->M0:LR/y;

    .line 138
    .line 139
    iget-object v0, p1, LR/y;->a:Landroid/os/Handler;

    .line 140
    .line 141
    if-eqz v0, :cond_5

    .line 142
    .line 143
    new-instance v1, Lx/h;

    .line 144
    .line 145
    invoke-direct {v1, p1, p2}, Lx/h;-><init>(LR/y;Z)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 149
    .line 150
    .line 151
    :cond_5
    return-void
.end method

.method public final b(LT/d;Lo/c;ILo/n;)Landroid/media/AudioTrack;
    .locals 9

    .line 1
    :try_start_0
    iget-object v0, p0, Lx/v;->p:Lx/w;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lx/w;->a(LT/d;Lo/c;I)Landroid/media/AudioTrack;

    .line 4
    .line 5
    .line 6
    move-result-object p2
    :try_end_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1

    .line 7
    invoke-virtual {p2}, Landroid/media/AudioTrack;->getState()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 p3, 0x1

    .line 12
    if-ne v1, p3, :cond_0

    .line 13
    .line 14
    return-object p2

    .line 15
    :cond_0
    :try_start_1
    invoke-virtual {p2}, Landroid/media/AudioTrack;->release()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 16
    .line 17
    .line 18
    :catch_0
    new-instance v0, Lx/j;

    .line 19
    .line 20
    iget v2, p1, LT/d;->b:I

    .line 21
    .line 22
    iget v3, p1, LT/d;->c:I

    .line 23
    .line 24
    iget v4, p1, LT/d;->a:I

    .line 25
    .line 26
    iget-boolean v6, p1, LT/d;->e:Z

    .line 27
    .line 28
    const/4 v7, 0x0

    .line 29
    move-object v5, p4

    .line 30
    invoke-direct/range {v0 .. v7}, Lx/j;-><init>(IIIILo/n;ZLjava/lang/RuntimeException;)V

    .line 31
    .line 32
    .line 33
    throw v0

    .line 34
    :catch_1
    move-exception v0

    .line 35
    :goto_0
    move-object v5, p4

    .line 36
    move-object p2, v0

    .line 37
    move-object v8, p2

    .line 38
    goto :goto_1

    .line 39
    :catch_2
    move-exception v0

    .line 40
    goto :goto_0

    .line 41
    :goto_1
    new-instance v1, Lx/j;

    .line 42
    .line 43
    iget v3, p1, LT/d;->b:I

    .line 44
    .line 45
    iget v4, p1, LT/d;->c:I

    .line 46
    .line 47
    move-object v6, v5

    .line 48
    iget v5, p1, LT/d;->a:I

    .line 49
    .line 50
    iget-boolean v7, p1, LT/d;->e:Z

    .line 51
    .line 52
    const/4 v2, 0x0

    .line 53
    invoke-direct/range {v1 .. v8}, Lx/j;-><init>(IIIILo/n;ZLjava/lang/RuntimeException;)V

    .line 54
    .line 55
    .line 56
    throw v1
.end method

.method public final c(Lx/p;)Landroid/media/AudioTrack;
    .locals 3

    .line 1
    :try_start_0
    invoke-virtual {p1}, Lx/p;->a()LT/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lx/v;->z:Lo/c;

    .line 6
    .line 7
    iget v2, p0, Lx/v;->X:I

    .line 8
    .line 9
    iget-object p1, p1, Lx/p;->a:Lo/n;

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1, v2, p1}, Lx/v;->b(LT/d;Lo/c;ILo/n;)Landroid/media/AudioTrack;

    .line 12
    .line 13
    .line 14
    move-result-object p1
    :try_end_0
    .catch Lx/j; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    return-object p1

    .line 16
    :catch_0
    move-exception p1

    .line 17
    iget-object v0, p0, Lx/v;->r:Lx/x;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Lx/x;->c(Ljava/lang/Exception;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    throw p1
.end method

.method public final d(Lo/n;[I)V
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    invoke-virtual {v1}, Lx/v;->q()V

    .line 6
    .line 7
    .line 8
    iget-object v0, v3, Lo/n;->n:Ljava/lang/String;

    .line 9
    .line 10
    iget v2, v3, Lo/n;->D:I

    .line 11
    .line 12
    iget v4, v3, Lo/n;->C:I

    .line 13
    .line 14
    iget v5, v3, Lo/n;->E:I

    .line 15
    .line 16
    const-string v6, "audio/raw"

    .line 17
    .line 18
    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v6

    .line 22
    iget-boolean v8, v1, Lx/v;->i:Z

    .line 23
    .line 24
    const/4 v9, 0x1

    .line 25
    const/4 v10, -0x1

    .line 26
    const/4 v11, 0x0

    .line 27
    if-eqz v6, :cond_4

    .line 28
    .line 29
    invoke-static {v5}, Lr/w;->F(I)Z

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    invoke-static {v6}, Lr/k;->c(Z)V

    .line 34
    .line 35
    .line 36
    invoke-static {v5, v4}, Lr/w;->z(II)I

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    new-instance v12, LS0/F;

    .line 41
    .line 42
    const/4 v13, 0x4

    .line 43
    invoke-direct {v12, v13}, LS0/C;-><init>(I)V

    .line 44
    .line 45
    .line 46
    iget-object v13, v1, Lx/v;->e:LS0/Z;

    .line 47
    .line 48
    invoke-virtual {v12, v13}, LS0/C;->c(Ljava/lang/Iterable;)V

    .line 49
    .line 50
    .line 51
    iget-object v13, v1, Lx/v;->b:LC/p;

    .line 52
    .line 53
    iget-object v13, v13, LC/p;->j:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v13, [Lp/d;

    .line 56
    .line 57
    array-length v14, v13

    .line 58
    invoke-static {v14, v13}, LS0/r;->b(I[Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v12, v14}, LS0/C;->d(I)V

    .line 62
    .line 63
    .line 64
    iget-object v15, v12, LS0/C;->a:[Ljava/lang/Object;

    .line 65
    .line 66
    iget v7, v12, LS0/C;->b:I

    .line 67
    .line 68
    invoke-static {v13, v11, v15, v7, v14}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 69
    .line 70
    .line 71
    iget v7, v12, LS0/C;->b:I

    .line 72
    .line 73
    add-int/2addr v7, v14

    .line 74
    iput v7, v12, LS0/C;->b:I

    .line 75
    .line 76
    new-instance v7, Lp/a;

    .line 77
    .line 78
    invoke-virtual {v12}, LS0/F;->f()LS0/Z;

    .line 79
    .line 80
    .line 81
    move-result-object v12

    .line 82
    invoke-direct {v7, v12}, Lp/a;-><init>(LS0/I;)V

    .line 83
    .line 84
    .line 85
    iget-object v12, v1, Lx/v;->u:Lp/a;

    .line 86
    .line 87
    invoke-virtual {v7, v12}, Lp/a;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v12

    .line 91
    if-eqz v12, :cond_0

    .line 92
    .line 93
    iget-object v7, v1, Lx/v;->u:Lp/a;

    .line 94
    .line 95
    :cond_0
    iget v12, v3, Lo/n;->F:I

    .line 96
    .line 97
    iget v13, v3, Lo/n;->G:I

    .line 98
    .line 99
    iget-object v14, v1, Lx/v;->d:Lx/C;

    .line 100
    .line 101
    iput v12, v14, Lx/C;->i:I

    .line 102
    .line 103
    iput v13, v14, Lx/C;->j:I

    .line 104
    .line 105
    iget-object v12, v1, Lx/v;->c:Lx/o;

    .line 106
    .line 107
    move-object/from16 v13, p2

    .line 108
    .line 109
    iput-object v13, v12, Lx/o;->i:[I

    .line 110
    .line 111
    new-instance v12, Lp/b;

    .line 112
    .line 113
    invoke-direct {v12, v2, v4, v5}, Lp/b;-><init>(III)V

    .line 114
    .line 115
    .line 116
    :try_start_0
    iget-object v2, v7, Lp/a;->a:LS0/I;

    .line 117
    .line 118
    sget-object v4, Lp/b;->e:Lp/b;

    .line 119
    .line 120
    invoke-virtual {v12, v4}, Lp/b;->equals(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v4

    .line 124
    if-nez v4, :cond_3

    .line 125
    .line 126
    const/4 v4, 0x0

    .line 127
    :goto_0
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->size()I

    .line 128
    .line 129
    .line 130
    move-result v5

    .line 131
    if-ge v4, v5, :cond_2

    .line 132
    .line 133
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    check-cast v5, Lp/d;

    .line 138
    .line 139
    invoke-interface {v5, v12}, Lp/d;->b(Lp/b;)Lp/b;

    .line 140
    .line 141
    .line 142
    move-result-object v13

    .line 143
    invoke-interface {v5}, Lp/d;->a()Z

    .line 144
    .line 145
    .line 146
    move-result v5

    .line 147
    if-eqz v5, :cond_1

    .line 148
    .line 149
    sget-object v5, Lp/b;->e:Lp/b;

    .line 150
    .line 151
    invoke-virtual {v13, v5}, Lp/b;->equals(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v5

    .line 155
    xor-int/lit8 v5, v5, 0x1

    .line 156
    .line 157
    invoke-static {v5}, Lr/k;->g(Z)V
    :try_end_0
    .catch Lp/c; {:try_start_0 .. :try_end_0} :catch_0

    .line 158
    .line 159
    .line 160
    move-object v12, v13

    .line 161
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 162
    .line 163
    goto :goto_0

    .line 164
    :cond_2
    iget v2, v12, Lp/b;->b:I

    .line 165
    .line 166
    iget v4, v12, Lp/b;->c:I

    .line 167
    .line 168
    iget v5, v12, Lp/b;->a:I

    .line 169
    .line 170
    invoke-static {v2}, Lr/w;->q(I)I

    .line 171
    .line 172
    .line 173
    move-result v12

    .line 174
    invoke-static {v4, v2}, Lr/w;->z(II)I

    .line 175
    .line 176
    .line 177
    move-result v2

    .line 178
    move v13, v6

    .line 179
    move v6, v2

    .line 180
    move v2, v13

    .line 181
    move-object v13, v7

    .line 182
    move v7, v5

    .line 183
    move-object v5, v13

    .line 184
    move v13, v12

    .line 185
    move v12, v8

    .line 186
    move v8, v13

    .line 187
    move v13, v11

    .line 188
    move v14, v13

    .line 189
    goto/16 :goto_3

    .line 190
    .line 191
    :cond_3
    :try_start_1
    new-instance v0, Lp/c;

    .line 192
    .line 193
    invoke-direct {v0, v12}, Lp/c;-><init>(Lp/b;)V

    .line 194
    .line 195
    .line 196
    throw v0
    :try_end_1
    .catch Lp/c; {:try_start_1 .. :try_end_1} :catch_0

    .line 197
    :catch_0
    move-exception v0

    .line 198
    new-instance v2, Lx/i;

    .line 199
    .line 200
    invoke-direct {v2, v0, v3}, Lx/i;-><init>(Lp/c;Lo/n;)V

    .line 201
    .line 202
    .line 203
    throw v2

    .line 204
    :cond_4
    new-instance v7, Lp/a;

    .line 205
    .line 206
    sget-object v5, LS0/Z;->n:LS0/Z;

    .line 207
    .line 208
    invoke-direct {v7, v5}, Lp/a;-><init>(LS0/I;)V

    .line 209
    .line 210
    .line 211
    iget v5, v1, Lx/v;->j:I

    .line 212
    .line 213
    if-eqz v5, :cond_5

    .line 214
    .line 215
    invoke-virtual/range {p0 .. p1}, Lx/v;->h(Lo/n;)Lx/f;

    .line 216
    .line 217
    .line 218
    move-result-object v5

    .line 219
    goto :goto_1

    .line 220
    :cond_5
    sget-object v5, Lx/f;->d:Lx/f;

    .line 221
    .line 222
    :goto_1
    iget v6, v1, Lx/v;->j:I

    .line 223
    .line 224
    if-eqz v6, :cond_6

    .line 225
    .line 226
    iget-boolean v6, v5, Lx/f;->a:Z

    .line 227
    .line 228
    if-eqz v6, :cond_6

    .line 229
    .line 230
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 231
    .line 232
    .line 233
    iget-object v6, v3, Lo/n;->k:Ljava/lang/String;

    .line 234
    .line 235
    invoke-static {v0, v6}, Lo/C;->c(Ljava/lang/String;Ljava/lang/String;)I

    .line 236
    .line 237
    .line 238
    move-result v6

    .line 239
    invoke-static {v4}, Lr/w;->q(I)I

    .line 240
    .line 241
    .line 242
    move-result v12

    .line 243
    iget-boolean v4, v5, Lx/f;->b:Z

    .line 244
    .line 245
    move v13, v4

    .line 246
    move v4, v6

    .line 247
    move-object v5, v7

    .line 248
    move v14, v9

    .line 249
    move v6, v10

    .line 250
    move v8, v12

    .line 251
    move v7, v2

    .line 252
    move v12, v14

    .line 253
    :goto_2
    move v2, v6

    .line 254
    goto :goto_3

    .line 255
    :cond_6
    iget-object v4, v1, Lx/v;->w:Lx/b;

    .line 256
    .line 257
    iget-object v5, v1, Lx/v;->z:Lo/c;

    .line 258
    .line 259
    invoke-virtual {v4, v5, v3}, Lx/b;->d(Lo/c;Lo/n;)Landroid/util/Pair;

    .line 260
    .line 261
    .line 262
    move-result-object v4

    .line 263
    if-eqz v4, :cond_18

    .line 264
    .line 265
    iget-object v5, v4, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 266
    .line 267
    check-cast v5, Ljava/lang/Integer;

    .line 268
    .line 269
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 270
    .line 271
    .line 272
    move-result v5

    .line 273
    iget-object v4, v4, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 274
    .line 275
    check-cast v4, Ljava/lang/Integer;

    .line 276
    .line 277
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 278
    .line 279
    .line 280
    move-result v12

    .line 281
    move v4, v12

    .line 282
    move v12, v8

    .line 283
    move v8, v4

    .line 284
    move v4, v5

    .line 285
    move-object v5, v7

    .line 286
    move v6, v10

    .line 287
    move v13, v11

    .line 288
    const/4 v14, 0x2

    .line 289
    move v7, v2

    .line 290
    goto :goto_2

    .line 291
    :goto_3
    const-string v15, ") for: "

    .line 292
    .line 293
    if-eqz v4, :cond_17

    .line 294
    .line 295
    if-eqz v8, :cond_16

    .line 296
    .line 297
    iget v15, v3, Lo/n;->j:I

    .line 298
    .line 299
    const-string v11, "audio/vnd.dts.hd;profile=lbr"

    .line 300
    .line 301
    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    move-result v0

    .line 305
    if-eqz v0, :cond_7

    .line 306
    .line 307
    if-ne v15, v10, :cond_7

    .line 308
    .line 309
    const v15, 0xbb800

    .line 310
    .line 311
    .line 312
    :cond_7
    invoke-static {v7, v8, v4}, Landroid/media/AudioTrack;->getMinBufferSize(III)I

    .line 313
    .line 314
    .line 315
    move-result v0

    .line 316
    const/4 v11, -0x2

    .line 317
    if-eq v0, v11, :cond_8

    .line 318
    .line 319
    move v11, v9

    .line 320
    goto :goto_4

    .line 321
    :cond_8
    const/4 v11, 0x0

    .line 322
    :goto_4
    invoke-static {v11}, Lr/k;->g(Z)V

    .line 323
    .line 324
    .line 325
    if-eq v6, v10, :cond_9

    .line 326
    .line 327
    move v11, v6

    .line 328
    goto :goto_5

    .line 329
    :cond_9
    move v11, v9

    .line 330
    :goto_5
    if-eqz v12, :cond_a

    .line 331
    .line 332
    const-wide/high16 v17, 0x4020000000000000L    # 8.0

    .line 333
    .line 334
    goto :goto_6

    .line 335
    :cond_a
    const-wide/high16 v17, 0x3ff0000000000000L    # 1.0

    .line 336
    .line 337
    :goto_6
    iget-object v10, v1, Lx/v;->n:Lx/w;

    .line 338
    .line 339
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 340
    .line 341
    .line 342
    const-wide/32 v20, 0xf4240

    .line 343
    .line 344
    .line 345
    if-eqz v14, :cond_14

    .line 346
    .line 347
    if-eq v14, v9, :cond_13

    .line 348
    .line 349
    move/from16 v22, v9

    .line 350
    .line 351
    const/4 v9, 0x2

    .line 352
    if-ne v14, v9, :cond_12

    .line 353
    .line 354
    const/4 v9, 0x5

    .line 355
    const/16 v10, 0x8

    .line 356
    .line 357
    if-ne v4, v9, :cond_b

    .line 358
    .line 359
    const v9, 0x7a120

    .line 360
    .line 361
    .line 362
    :goto_7
    move/from16 v16, v10

    .line 363
    .line 364
    :goto_8
    const/4 v10, -0x1

    .line 365
    goto :goto_9

    .line 366
    :cond_b
    if-ne v4, v10, :cond_c

    .line 367
    .line 368
    const v9, 0xf4240

    .line 369
    .line 370
    .line 371
    goto :goto_7

    .line 372
    :cond_c
    move/from16 v16, v10

    .line 373
    .line 374
    const v9, 0x3d090

    .line 375
    .line 376
    .line 377
    goto :goto_8

    .line 378
    :goto_9
    if-eq v15, v10, :cond_11

    .line 379
    .line 380
    sget-object v10, Ljava/math/RoundingMode;->CEILING:Ljava/math/RoundingMode;

    .line 381
    .line 382
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 383
    .line 384
    .line 385
    div-int/lit8 v19, v15, 0x8

    .line 386
    .line 387
    mul-int v23, v16, v19

    .line 388
    .line 389
    sub-int v23, v15, v23

    .line 390
    .line 391
    if-nez v23, :cond_d

    .line 392
    .line 393
    goto :goto_b

    .line 394
    :cond_d
    xor-int/lit8 v15, v15, 0x8

    .line 395
    .line 396
    shr-int/lit8 v15, v15, 0x1f

    .line 397
    .line 398
    or-int/lit8 v15, v15, 0x1

    .line 399
    .line 400
    sget-object v24, LU0/d;->a:[I

    .line 401
    .line 402
    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    .line 403
    .line 404
    .line 405
    move-result v10

    .line 406
    aget v10, v24, v10

    .line 407
    .line 408
    packed-switch v10, :pswitch_data_0

    .line 409
    .line 410
    .line 411
    new-instance v0, Ljava/lang/AssertionError;

    .line 412
    .line 413
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 414
    .line 415
    .line 416
    throw v0

    .line 417
    :pswitch_0
    invoke-static/range {v23 .. v23}, Ljava/lang/Math;->abs(I)I

    .line 418
    .line 419
    .line 420
    move-result v10

    .line 421
    invoke-static/range {v16 .. v16}, Ljava/lang/Math;->abs(I)I

    .line 422
    .line 423
    .line 424
    move-result v16

    .line 425
    sub-int v16, v16, v10

    .line 426
    .line 427
    sub-int v10, v10, v16

    .line 428
    .line 429
    if-nez v10, :cond_e

    .line 430
    .line 431
    sget-object v10, Ljava/math/RoundingMode;->HALF_UP:Ljava/math/RoundingMode;

    .line 432
    .line 433
    sget-object v10, Ljava/math/RoundingMode;->HALF_EVEN:Ljava/math/RoundingMode;

    .line 434
    .line 435
    goto :goto_b

    .line 436
    :cond_e
    if-lez v10, :cond_f

    .line 437
    .line 438
    goto :goto_a

    .line 439
    :pswitch_1
    if-lez v15, :cond_f

    .line 440
    .line 441
    goto :goto_a

    .line 442
    :pswitch_2
    if-gez v15, :cond_f

    .line 443
    .line 444
    :goto_a
    :pswitch_3
    add-int v19, v19, v15

    .line 445
    .line 446
    goto :goto_b

    .line 447
    :pswitch_4
    if-nez v23, :cond_10

    .line 448
    .line 449
    :cond_f
    :goto_b
    :pswitch_5
    move/from16 v16, v2

    .line 450
    .line 451
    move/from16 v10, v19

    .line 452
    .line 453
    goto :goto_c

    .line 454
    :cond_10
    new-instance v0, Ljava/lang/ArithmeticException;

    .line 455
    .line 456
    const-string v2, "mode was UNNECESSARY, but rounding was necessary"

    .line 457
    .line 458
    invoke-direct {v0, v2}, Ljava/lang/ArithmeticException;-><init>(Ljava/lang/String;)V

    .line 459
    .line 460
    .line 461
    throw v0

    .line 462
    :cond_11
    invoke-static {v4}, Lx/w;->c(I)I

    .line 463
    .line 464
    .line 465
    move-result v19

    .line 466
    goto :goto_b

    .line 467
    :goto_c
    int-to-long v2, v9

    .line 468
    int-to-long v9, v10

    .line 469
    mul-long/2addr v2, v9

    .line 470
    div-long v2, v2, v20

    .line 471
    .line 472
    invoke-static {v2, v3}, La/a;->k(J)I

    .line 473
    .line 474
    .line 475
    move-result v2

    .line 476
    :goto_d
    move/from16 p2, v4

    .line 477
    .line 478
    goto :goto_e

    .line 479
    :cond_12
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 480
    .line 481
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 482
    .line 483
    .line 484
    throw v0

    .line 485
    :cond_13
    move/from16 v16, v2

    .line 486
    .line 487
    move/from16 v22, v9

    .line 488
    .line 489
    invoke-static {v4}, Lx/w;->c(I)I

    .line 490
    .line 491
    .line 492
    move-result v2

    .line 493
    const v3, 0x2faf080

    .line 494
    .line 495
    .line 496
    int-to-long v9, v3

    .line 497
    int-to-long v2, v2

    .line 498
    mul-long/2addr v9, v2

    .line 499
    div-long v9, v9, v20

    .line 500
    .line 501
    invoke-static {v9, v10}, La/a;->k(J)I

    .line 502
    .line 503
    .line 504
    move-result v2

    .line 505
    goto :goto_d

    .line 506
    :cond_14
    move/from16 v16, v2

    .line 507
    .line 508
    move/from16 v22, v9

    .line 509
    .line 510
    mul-int/lit8 v2, v0, 0x4

    .line 511
    .line 512
    const v3, 0x3d090

    .line 513
    .line 514
    .line 515
    int-to-long v9, v3

    .line 516
    move/from16 p2, v4

    .line 517
    .line 518
    int-to-long v3, v7

    .line 519
    mul-long/2addr v9, v3

    .line 520
    move-wide/from16 v23, v3

    .line 521
    .line 522
    int-to-long v3, v11

    .line 523
    mul-long/2addr v9, v3

    .line 524
    div-long v9, v9, v20

    .line 525
    .line 526
    invoke-static {v9, v10}, La/a;->k(J)I

    .line 527
    .line 528
    .line 529
    move-result v9

    .line 530
    const v10, 0xb71b0

    .line 531
    .line 532
    .line 533
    move-wide/from16 v25, v3

    .line 534
    .line 535
    int-to-long v3, v10

    .line 536
    mul-long v3, v3, v23

    .line 537
    .line 538
    mul-long v3, v3, v25

    .line 539
    .line 540
    div-long v3, v3, v20

    .line 541
    .line 542
    invoke-static {v3, v4}, La/a;->k(J)I

    .line 543
    .line 544
    .line 545
    move-result v3

    .line 546
    invoke-static {v2, v9, v3}, Lr/w;->i(III)I

    .line 547
    .line 548
    .line 549
    move-result v2

    .line 550
    :goto_e
    int-to-double v2, v2

    .line 551
    mul-double v2, v2, v17

    .line 552
    .line 553
    double-to-int v2, v2

    .line 554
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 555
    .line 556
    .line 557
    move-result v0

    .line 558
    add-int/2addr v0, v11

    .line 559
    add-int/lit8 v0, v0, -0x1

    .line 560
    .line 561
    div-int/2addr v0, v11

    .line 562
    mul-int v10, v0, v11

    .line 563
    .line 564
    const/4 v0, 0x0

    .line 565
    iput-boolean v0, v1, Lx/v;->d0:Z

    .line 566
    .line 567
    new-instance v2, Lx/p;

    .line 568
    .line 569
    move-object v11, v5

    .line 570
    move v5, v14

    .line 571
    iget-boolean v14, v1, Lx/v;->a0:Z

    .line 572
    .line 573
    move-object/from16 v3, p1

    .line 574
    .line 575
    move/from16 v9, p2

    .line 576
    .line 577
    move/from16 v4, v16

    .line 578
    .line 579
    invoke-direct/range {v2 .. v14}, Lx/p;-><init>(Lo/n;IIIIIIILp/a;ZZZ)V

    .line 580
    .line 581
    .line 582
    invoke-virtual {v1}, Lx/v;->o()Z

    .line 583
    .line 584
    .line 585
    move-result v0

    .line 586
    if-eqz v0, :cond_15

    .line 587
    .line 588
    iput-object v2, v1, Lx/v;->s:Lx/p;

    .line 589
    .line 590
    return-void

    .line 591
    :cond_15
    iput-object v2, v1, Lx/v;->t:Lx/p;

    .line 592
    .line 593
    return-void

    .line 594
    :cond_16
    move v5, v14

    .line 595
    new-instance v0, Lx/i;

    .line 596
    .line 597
    new-instance v2, Ljava/lang/StringBuilder;

    .line 598
    .line 599
    const-string v4, "Invalid output channel config (mode="

    .line 600
    .line 601
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 602
    .line 603
    .line 604
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 605
    .line 606
    .line 607
    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 608
    .line 609
    .line 610
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 611
    .line 612
    .line 613
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 614
    .line 615
    .line 616
    move-result-object v2

    .line 617
    invoke-direct {v0, v2, v3}, Lx/i;-><init>(Ljava/lang/String;Lo/n;)V

    .line 618
    .line 619
    .line 620
    throw v0

    .line 621
    :cond_17
    move v5, v14

    .line 622
    new-instance v0, Lx/i;

    .line 623
    .line 624
    new-instance v2, Ljava/lang/StringBuilder;

    .line 625
    .line 626
    const-string v4, "Invalid output encoding (mode="

    .line 627
    .line 628
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 629
    .line 630
    .line 631
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 632
    .line 633
    .line 634
    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 635
    .line 636
    .line 637
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 638
    .line 639
    .line 640
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 641
    .line 642
    .line 643
    move-result-object v2

    .line 644
    invoke-direct {v0, v2, v3}, Lx/i;-><init>(Ljava/lang/String;Lo/n;)V

    .line 645
    .line 646
    .line 647
    throw v0

    .line 648
    :cond_18
    new-instance v0, Lx/i;

    .line 649
    .line 650
    new-instance v2, Ljava/lang/StringBuilder;

    .line 651
    .line 652
    const-string v4, "Unable to configure passthrough for: "

    .line 653
    .line 654
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 655
    .line 656
    .line 657
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 658
    .line 659
    .line 660
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 661
    .line 662
    .line 663
    move-result-object v2

    .line 664
    invoke-direct {v0, v2, v3}, Lx/i;-><init>(Ljava/lang/String;Lo/n;)V

    .line 665
    .line 666
    .line 667
    throw v0

    .line 668
    nop

    .line 669
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_5
        :pswitch_2
        :pswitch_3
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final e(J)V
    .locals 12

    .line 1
    iget-object v0, p0, Lx/v;->m:Lx/s;

    .line 2
    .line 3
    iget-object v1, p0, Lx/v;->R:Ljava/nio/ByteBuffer;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto/16 :goto_7

    .line 8
    .line 9
    :cond_0
    iget-object v1, v0, Lx/s;->a:Ljava/lang/Exception;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x1

    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    sget-object v1, Lx/v;->j0:Ljava/lang/Object;

    .line 17
    .line 18
    monitor-enter v1

    .line 19
    :try_start_0
    sget v4, Lx/v;->l0:I

    .line 20
    .line 21
    if-lez v4, :cond_2

    .line 22
    .line 23
    move v4, v3

    .line 24
    goto :goto_0

    .line 25
    :cond_2
    move v4, v2

    .line 26
    :goto_0
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    if-eqz v4, :cond_3

    .line 28
    .line 29
    goto/16 :goto_7

    .line 30
    .line 31
    :cond_3
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 32
    .line 33
    .line 34
    move-result-wide v4

    .line 35
    iget-wide v6, v0, Lx/s;->c:J

    .line 36
    .line 37
    cmp-long v1, v4, v6

    .line 38
    .line 39
    if-gez v1, :cond_4

    .line 40
    .line 41
    goto/16 :goto_7

    .line 42
    .line 43
    :cond_4
    :goto_1
    iget-object v1, p0, Lx/v;->R:Ljava/nio/ByteBuffer;

    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/nio/Buffer;->remaining()I

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    iget-boolean v1, p0, Lx/v;->a0:Z

    .line 50
    .line 51
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    if-eqz v1, :cond_d

    .line 57
    .line 58
    cmp-long v1, p1, v10

    .line 59
    .line 60
    if-eqz v1, :cond_5

    .line 61
    .line 62
    move v1, v3

    .line 63
    goto :goto_2

    .line 64
    :cond_5
    move v1, v2

    .line 65
    :goto_2
    invoke-static {v1}, Lr/k;->g(Z)V

    .line 66
    .line 67
    .line 68
    const-wide/high16 v4, -0x8000000000000000L

    .line 69
    .line 70
    cmp-long v1, p1, v4

    .line 71
    .line 72
    if-nez v1, :cond_6

    .line 73
    .line 74
    iget-wide p1, p0, Lx/v;->b0:J

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_6
    iput-wide p1, p0, Lx/v;->b0:J

    .line 78
    .line 79
    :goto_3
    iget-object v4, p0, Lx/v;->v:Landroid/media/AudioTrack;

    .line 80
    .line 81
    iget-object v5, p0, Lx/v;->R:Ljava/nio/ByteBuffer;

    .line 82
    .line 83
    sget v1, Lr/w;->a:I

    .line 84
    .line 85
    const/16 v7, 0x1a

    .line 86
    .line 87
    const-wide/16 v8, 0x3e8

    .line 88
    .line 89
    if-lt v1, v7, :cond_7

    .line 90
    .line 91
    const/4 v7, 0x1

    .line 92
    mul-long/2addr v8, p1

    .line 93
    invoke-virtual/range {v4 .. v9}, Landroid/media/AudioTrack;->write(Ljava/nio/ByteBuffer;IIJ)I

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    goto :goto_4

    .line 98
    :cond_7
    iget-object v1, p0, Lx/v;->E:Ljava/nio/ByteBuffer;

    .line 99
    .line 100
    if-nez v1, :cond_8

    .line 101
    .line 102
    const/16 v1, 0x10

    .line 103
    .line 104
    invoke-static {v1}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    iput-object v1, p0, Lx/v;->E:Ljava/nio/ByteBuffer;

    .line 109
    .line 110
    sget-object v7, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 111
    .line 112
    invoke-virtual {v1, v7}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 113
    .line 114
    .line 115
    iget-object v1, p0, Lx/v;->E:Ljava/nio/ByteBuffer;

    .line 116
    .line 117
    const v7, 0x55550001

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1, v7}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 121
    .line 122
    .line 123
    :cond_8
    iget v1, p0, Lx/v;->F:I

    .line 124
    .line 125
    if-nez v1, :cond_9

    .line 126
    .line 127
    iget-object v1, p0, Lx/v;->E:Ljava/nio/ByteBuffer;

    .line 128
    .line 129
    const/4 v7, 0x4

    .line 130
    invoke-virtual {v1, v7, v6}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 131
    .line 132
    .line 133
    iget-object v1, p0, Lx/v;->E:Ljava/nio/ByteBuffer;

    .line 134
    .line 135
    const/16 v7, 0x8

    .line 136
    .line 137
    mul-long/2addr p1, v8

    .line 138
    invoke-virtual {v1, v7, p1, p2}, Ljava/nio/ByteBuffer;->putLong(IJ)Ljava/nio/ByteBuffer;

    .line 139
    .line 140
    .line 141
    iget-object p1, p0, Lx/v;->E:Ljava/nio/ByteBuffer;

    .line 142
    .line 143
    invoke-virtual {p1, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 144
    .line 145
    .line 146
    iput v6, p0, Lx/v;->F:I

    .line 147
    .line 148
    :cond_9
    iget-object p1, p0, Lx/v;->E:Ljava/nio/ByteBuffer;

    .line 149
    .line 150
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    if-lez p1, :cond_b

    .line 155
    .line 156
    iget-object p2, p0, Lx/v;->E:Ljava/nio/ByteBuffer;

    .line 157
    .line 158
    invoke-virtual {v4, p2, p1, v3}, Landroid/media/AudioTrack;->write(Ljava/nio/ByteBuffer;II)I

    .line 159
    .line 160
    .line 161
    move-result p2

    .line 162
    if-gez p2, :cond_a

    .line 163
    .line 164
    iput v2, p0, Lx/v;->F:I

    .line 165
    .line 166
    move p1, p2

    .line 167
    goto :goto_4

    .line 168
    :cond_a
    if-ge p2, p1, :cond_b

    .line 169
    .line 170
    move p1, v2

    .line 171
    goto :goto_4

    .line 172
    :cond_b
    invoke-virtual {v4, v5, v6, v3}, Landroid/media/AudioTrack;->write(Ljava/nio/ByteBuffer;II)I

    .line 173
    .line 174
    .line 175
    move-result p1

    .line 176
    if-gez p1, :cond_c

    .line 177
    .line 178
    iput v2, p0, Lx/v;->F:I

    .line 179
    .line 180
    goto :goto_4

    .line 181
    :cond_c
    iget p2, p0, Lx/v;->F:I

    .line 182
    .line 183
    sub-int/2addr p2, p1

    .line 184
    iput p2, p0, Lx/v;->F:I

    .line 185
    .line 186
    goto :goto_4

    .line 187
    :cond_d
    iget-object p1, p0, Lx/v;->v:Landroid/media/AudioTrack;

    .line 188
    .line 189
    iget-object p2, p0, Lx/v;->R:Ljava/nio/ByteBuffer;

    .line 190
    .line 191
    invoke-virtual {p1, p2, v6, v3}, Landroid/media/AudioTrack;->write(Ljava/nio/ByteBuffer;II)I

    .line 192
    .line 193
    .line 194
    move-result p1

    .line 195
    :goto_4
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 196
    .line 197
    .line 198
    move-result-wide v4

    .line 199
    iput-wide v4, p0, Lx/v;->c0:J

    .line 200
    .line 201
    const-wide/16 v4, 0x0

    .line 202
    .line 203
    if-gez p1, :cond_15

    .line 204
    .line 205
    sget p2, Lr/w;->a:I

    .line 206
    .line 207
    const/16 v1, 0x18

    .line 208
    .line 209
    if-lt p2, v1, :cond_e

    .line 210
    .line 211
    const/4 p2, -0x6

    .line 212
    if-eq p1, p2, :cond_f

    .line 213
    .line 214
    :cond_e
    const/16 p2, -0x20

    .line 215
    .line 216
    if-ne p1, p2, :cond_12

    .line 217
    .line 218
    :cond_f
    invoke-virtual {p0}, Lx/v;->k()J

    .line 219
    .line 220
    .line 221
    move-result-wide v6

    .line 222
    cmp-long p2, v6, v4

    .line 223
    .line 224
    if-lez p2, :cond_11

    .line 225
    .line 226
    :cond_10
    :goto_5
    move v2, v3

    .line 227
    goto :goto_6

    .line 228
    :cond_11
    iget-object p2, p0, Lx/v;->v:Landroid/media/AudioTrack;

    .line 229
    .line 230
    invoke-static {p2}, Lx/v;->p(Landroid/media/AudioTrack;)Z

    .line 231
    .line 232
    .line 233
    move-result p2

    .line 234
    if-eqz p2, :cond_12

    .line 235
    .line 236
    iget-object p2, p0, Lx/v;->t:Lx/p;

    .line 237
    .line 238
    iget p2, p2, Lx/p;->c:I

    .line 239
    .line 240
    if-ne p2, v3, :cond_10

    .line 241
    .line 242
    iput-boolean v3, p0, Lx/v;->d0:Z

    .line 243
    .line 244
    goto :goto_5

    .line 245
    :cond_12
    :goto_6
    new-instance p2, Lx/k;

    .line 246
    .line 247
    iget-object v1, p0, Lx/v;->t:Lx/p;

    .line 248
    .line 249
    iget-object v1, v1, Lx/p;->a:Lo/n;

    .line 250
    .line 251
    invoke-direct {p2, p1, v1, v2}, Lx/k;-><init>(ILo/n;Z)V

    .line 252
    .line 253
    .line 254
    iget-object p1, p0, Lx/v;->r:Lx/x;

    .line 255
    .line 256
    if-eqz p1, :cond_13

    .line 257
    .line 258
    invoke-virtual {p1, p2}, Lx/x;->c(Ljava/lang/Exception;)V

    .line 259
    .line 260
    .line 261
    :cond_13
    iget-boolean p1, p2, Lx/k;->k:Z

    .line 262
    .line 263
    if-nez p1, :cond_14

    .line 264
    .line 265
    invoke-virtual {v0, p2}, Lx/s;->a(Ljava/lang/Exception;)V

    .line 266
    .line 267
    .line 268
    return-void

    .line 269
    :cond_14
    sget-object p1, Lx/b;->c:Lx/b;

    .line 270
    .line 271
    iput-object p1, p0, Lx/v;->w:Lx/b;

    .line 272
    .line 273
    throw p2

    .line 274
    :cond_15
    const/4 p2, 0x0

    .line 275
    iput-object p2, v0, Lx/s;->a:Ljava/lang/Exception;

    .line 276
    .line 277
    iput-wide v10, v0, Lx/s;->b:J

    .line 278
    .line 279
    iput-wide v10, v0, Lx/s;->c:J

    .line 280
    .line 281
    iget-object v0, p0, Lx/v;->v:Landroid/media/AudioTrack;

    .line 282
    .line 283
    invoke-static {v0}, Lx/v;->p(Landroid/media/AudioTrack;)Z

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    if-eqz v0, :cond_17

    .line 288
    .line 289
    iget-wide v0, p0, Lx/v;->J:J

    .line 290
    .line 291
    cmp-long v0, v0, v4

    .line 292
    .line 293
    if-lez v0, :cond_16

    .line 294
    .line 295
    iput-boolean v2, p0, Lx/v;->e0:Z

    .line 296
    .line 297
    :cond_16
    iget-boolean v0, p0, Lx/v;->V:Z

    .line 298
    .line 299
    if-eqz v0, :cond_17

    .line 300
    .line 301
    iget-object v0, p0, Lx/v;->r:Lx/x;

    .line 302
    .line 303
    if-eqz v0, :cond_17

    .line 304
    .line 305
    if-ge p1, v6, :cond_17

    .line 306
    .line 307
    iget-boolean v1, p0, Lx/v;->e0:Z

    .line 308
    .line 309
    if-nez v1, :cond_17

    .line 310
    .line 311
    iget-object v0, v0, Lx/x;->j:Ljava/lang/Object;

    .line 312
    .line 313
    check-cast v0, Lx/y;

    .line 314
    .line 315
    iget-object v0, v0, LE/v;->O:Lv/E;

    .line 316
    .line 317
    if-eqz v0, :cond_17

    .line 318
    .line 319
    iget-object v0, v0, Lv/E;->a:Lv/J;

    .line 320
    .line 321
    iput-boolean v3, v0, Lv/J;->U:Z

    .line 322
    .line 323
    :cond_17
    iget-object v0, p0, Lx/v;->t:Lx/p;

    .line 324
    .line 325
    iget v0, v0, Lx/p;->c:I

    .line 326
    .line 327
    if-nez v0, :cond_18

    .line 328
    .line 329
    iget-wide v4, p0, Lx/v;->I:J

    .line 330
    .line 331
    int-to-long v7, p1

    .line 332
    add-long/2addr v4, v7

    .line 333
    iput-wide v4, p0, Lx/v;->I:J

    .line 334
    .line 335
    :cond_18
    if-ne p1, v6, :cond_1b

    .line 336
    .line 337
    if-eqz v0, :cond_1a

    .line 338
    .line 339
    iget-object p1, p0, Lx/v;->R:Ljava/nio/ByteBuffer;

    .line 340
    .line 341
    iget-object v0, p0, Lx/v;->P:Ljava/nio/ByteBuffer;

    .line 342
    .line 343
    if-ne p1, v0, :cond_19

    .line 344
    .line 345
    move v2, v3

    .line 346
    :cond_19
    invoke-static {v2}, Lr/k;->g(Z)V

    .line 347
    .line 348
    .line 349
    iget-wide v0, p0, Lx/v;->J:J

    .line 350
    .line 351
    iget p1, p0, Lx/v;->K:I

    .line 352
    .line 353
    int-to-long v2, p1

    .line 354
    iget p1, p0, Lx/v;->Q:I

    .line 355
    .line 356
    int-to-long v4, p1

    .line 357
    mul-long/2addr v2, v4

    .line 358
    add-long/2addr v2, v0

    .line 359
    iput-wide v2, p0, Lx/v;->J:J

    .line 360
    .line 361
    :cond_1a
    iput-object p2, p0, Lx/v;->R:Ljava/nio/ByteBuffer;

    .line 362
    .line 363
    :cond_1b
    :goto_7
    return-void

    .line 364
    :catchall_0
    move-exception v0

    .line 365
    move-object p1, v0

    .line 366
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 367
    throw p1
.end method

.method public final f()Z
    .locals 6

    .line 1
    iget-object v0, p0, Lx/v;->u:Lp/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lp/a;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-wide/high16 v1, -0x8000000000000000L

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x1

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, v1, v2}, Lx/v;->e(J)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lx/v;->R:Ljava/nio/ByteBuffer;

    .line 17
    .line 18
    if-nez v0, :cond_4

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    iget-object v0, p0, Lx/v;->u:Lp/a;

    .line 22
    .line 23
    invoke-virtual {v0}, Lp/a;->d()Z

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    if-eqz v5, :cond_2

    .line 28
    .line 29
    iget-boolean v5, v0, Lp/a;->d:Z

    .line 30
    .line 31
    if-eqz v5, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iput-boolean v4, v0, Lp/a;->d:Z

    .line 35
    .line 36
    iget-object v0, v0, Lp/a;->b:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Lp/d;

    .line 43
    .line 44
    invoke-interface {v0}, Lp/d;->d()V

    .line 45
    .line 46
    .line 47
    :cond_2
    :goto_0
    invoke-virtual {p0, v1, v2}, Lx/v;->t(J)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lx/v;->u:Lp/a;

    .line 51
    .line 52
    invoke-virtual {v0}, Lp/a;->c()Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_4

    .line 57
    .line 58
    iget-object v0, p0, Lx/v;->R:Ljava/nio/ByteBuffer;

    .line 59
    .line 60
    if-eqz v0, :cond_3

    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-nez v0, :cond_4

    .line 67
    .line 68
    :cond_3
    :goto_1
    return v4

    .line 69
    :cond_4
    return v3
.end method

.method public final g()V
    .locals 11

    .line 1
    invoke-virtual {p0}, Lx/v;->o()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz v0, :cond_5

    .line 9
    .line 10
    iput-wide v1, p0, Lx/v;->G:J

    .line 11
    .line 12
    iput-wide v1, p0, Lx/v;->H:J

    .line 13
    .line 14
    iput-wide v1, p0, Lx/v;->I:J

    .line 15
    .line 16
    iput-wide v1, p0, Lx/v;->J:J

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-boolean v0, p0, Lx/v;->e0:Z

    .line 20
    .line 21
    iput v0, p0, Lx/v;->K:I

    .line 22
    .line 23
    new-instance v4, Lx/q;

    .line 24
    .line 25
    iget-object v5, p0, Lx/v;->C:Lo/F;

    .line 26
    .line 27
    const-wide/16 v6, 0x0

    .line 28
    .line 29
    const-wide/16 v8, 0x0

    .line 30
    .line 31
    invoke-direct/range {v4 .. v9}, Lx/q;-><init>(Lo/F;JJ)V

    .line 32
    .line 33
    .line 34
    iput-object v4, p0, Lx/v;->B:Lx/q;

    .line 35
    .line 36
    iput-wide v1, p0, Lx/v;->N:J

    .line 37
    .line 38
    iput-object v3, p0, Lx/v;->A:Lx/q;

    .line 39
    .line 40
    iget-object v4, p0, Lx/v;->h:Ljava/util/ArrayDeque;

    .line 41
    .line 42
    invoke-virtual {v4}, Ljava/util/ArrayDeque;->clear()V

    .line 43
    .line 44
    .line 45
    iput-object v3, p0, Lx/v;->P:Ljava/nio/ByteBuffer;

    .line 46
    .line 47
    iput v0, p0, Lx/v;->Q:I

    .line 48
    .line 49
    iput-object v3, p0, Lx/v;->R:Ljava/nio/ByteBuffer;

    .line 50
    .line 51
    iput-boolean v0, p0, Lx/v;->T:Z

    .line 52
    .line 53
    iput-boolean v0, p0, Lx/v;->S:Z

    .line 54
    .line 55
    iput-boolean v0, p0, Lx/v;->U:Z

    .line 56
    .line 57
    iput-object v3, p0, Lx/v;->E:Ljava/nio/ByteBuffer;

    .line 58
    .line 59
    iput v0, p0, Lx/v;->F:I

    .line 60
    .line 61
    iget-object v0, p0, Lx/v;->d:Lx/C;

    .line 62
    .line 63
    iput-wide v1, v0, Lx/C;->o:J

    .line 64
    .line 65
    iget-object v0, p0, Lx/v;->t:Lx/p;

    .line 66
    .line 67
    iget-object v0, v0, Lx/p;->i:Lp/a;

    .line 68
    .line 69
    iput-object v0, p0, Lx/v;->u:Lp/a;

    .line 70
    .line 71
    invoke-virtual {v0}, Lp/a;->a()V

    .line 72
    .line 73
    .line 74
    iget-object v0, p0, Lx/v;->g:Lx/n;

    .line 75
    .line 76
    iget-object v0, v0, Lx/n;->c:Landroid/media/AudioTrack;

    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0}, Landroid/media/AudioTrack;->getPlayState()I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    const/4 v4, 0x3

    .line 86
    if-ne v0, v4, :cond_0

    .line 87
    .line 88
    iget-object v0, p0, Lx/v;->v:Landroid/media/AudioTrack;

    .line 89
    .line 90
    invoke-virtual {v0}, Landroid/media/AudioTrack;->pause()V

    .line 91
    .line 92
    .line 93
    :cond_0
    iget-object v0, p0, Lx/v;->v:Landroid/media/AudioTrack;

    .line 94
    .line 95
    invoke-static {v0}, Lx/v;->p(Landroid/media/AudioTrack;)Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_1

    .line 100
    .line 101
    iget-object v0, p0, Lx/v;->k:LC/p;

    .line 102
    .line 103
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    iget-object v4, p0, Lx/v;->v:Landroid/media/AudioTrack;

    .line 107
    .line 108
    iget-object v5, v0, LC/p;->k:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v5, Lx/u;

    .line 111
    .line 112
    invoke-static {v4, v5}, Lio/flutter/plugin/platform/o;->n(Landroid/media/AudioTrack;Lx/u;)V

    .line 113
    .line 114
    .line 115
    iget-object v0, v0, LC/p;->j:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v0, Landroid/os/Handler;

    .line 118
    .line 119
    invoke-virtual {v0, v3}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    :cond_1
    iget-object v0, p0, Lx/v;->t:Lx/p;

    .line 123
    .line 124
    invoke-virtual {v0}, Lx/p;->a()LT/d;

    .line 125
    .line 126
    .line 127
    move-result-object v8

    .line 128
    iget-object v0, p0, Lx/v;->s:Lx/p;

    .line 129
    .line 130
    if-eqz v0, :cond_2

    .line 131
    .line 132
    iput-object v0, p0, Lx/v;->t:Lx/p;

    .line 133
    .line 134
    iput-object v3, p0, Lx/v;->s:Lx/p;

    .line 135
    .line 136
    :cond_2
    iget-object v0, p0, Lx/v;->g:Lx/n;

    .line 137
    .line 138
    invoke-virtual {v0}, Lx/n;->d()V

    .line 139
    .line 140
    .line 141
    iput-object v3, v0, Lx/n;->c:Landroid/media/AudioTrack;

    .line 142
    .line 143
    iput-object v3, v0, Lx/n;->e:Lx/m;

    .line 144
    .line 145
    sget v0, Lr/w;->a:I

    .line 146
    .line 147
    const/16 v4, 0x18

    .line 148
    .line 149
    if-lt v0, v4, :cond_3

    .line 150
    .line 151
    iget-object v0, p0, Lx/v;->y:LC/p;

    .line 152
    .line 153
    if-eqz v0, :cond_3

    .line 154
    .line 155
    iget-object v4, v0, LC/p;->j:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast v4, Landroid/media/AudioTrack;

    .line 158
    .line 159
    iget-object v5, v0, LC/p;->l:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast v5, Lx/r;

    .line 162
    .line 163
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v4, v5}, Landroid/media/AudioTrack;->removeOnRoutingChangedListener(Landroid/media/AudioRouting$OnRoutingChangedListener;)V

    .line 167
    .line 168
    .line 169
    iput-object v3, v0, LC/p;->l:Ljava/lang/Object;

    .line 170
    .line 171
    iput-object v3, p0, Lx/v;->y:LC/p;

    .line 172
    .line 173
    :cond_3
    iget-object v5, p0, Lx/v;->v:Landroid/media/AudioTrack;

    .line 174
    .line 175
    iget-object v6, p0, Lx/v;->r:Lx/x;

    .line 176
    .line 177
    new-instance v7, Landroid/os/Handler;

    .line 178
    .line 179
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-direct {v7, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 184
    .line 185
    .line 186
    sget-object v10, Lx/v;->j0:Ljava/lang/Object;

    .line 187
    .line 188
    monitor-enter v10

    .line 189
    :try_start_0
    sget-object v0, Lx/v;->k0:Ljava/util/concurrent/ScheduledExecutorService;

    .line 190
    .line 191
    if-nez v0, :cond_4

    .line 192
    .line 193
    new-instance v0, Lr/u;

    .line 194
    .line 195
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 196
    .line 197
    .line 198
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newSingleThreadScheduledExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ScheduledExecutorService;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    sput-object v0, Lx/v;->k0:Ljava/util/concurrent/ScheduledExecutorService;

    .line 203
    .line 204
    goto :goto_0

    .line 205
    :catchall_0
    move-exception v0

    .line 206
    goto :goto_1

    .line 207
    :cond_4
    :goto_0
    sget v0, Lx/v;->l0:I

    .line 208
    .line 209
    add-int/lit8 v0, v0, 0x1

    .line 210
    .line 211
    sput v0, Lx/v;->l0:I

    .line 212
    .line 213
    sget-object v0, Lx/v;->k0:Ljava/util/concurrent/ScheduledExecutorService;

    .line 214
    .line 215
    new-instance v4, Lv/V;

    .line 216
    .line 217
    const/4 v9, 0x3

    .line 218
    invoke-direct/range {v4 .. v9}, Lv/V;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 219
    .line 220
    .line 221
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 222
    .line 223
    const-wide/16 v6, 0x14

    .line 224
    .line 225
    invoke-interface {v0, v4, v6, v7, v5}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 226
    .line 227
    .line 228
    monitor-exit v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 229
    iput-object v3, p0, Lx/v;->v:Landroid/media/AudioTrack;

    .line 230
    .line 231
    goto :goto_2

    .line 232
    :goto_1
    :try_start_1
    monitor-exit v10
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 233
    throw v0

    .line 234
    :cond_5
    :goto_2
    iget-object v0, p0, Lx/v;->m:Lx/s;

    .line 235
    .line 236
    iput-object v3, v0, Lx/s;->a:Ljava/lang/Exception;

    .line 237
    .line 238
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    iput-wide v4, v0, Lx/s;->b:J

    .line 244
    .line 245
    iput-wide v4, v0, Lx/s;->c:J

    .line 246
    .line 247
    iget-object v0, p0, Lx/v;->l:Lx/s;

    .line 248
    .line 249
    iput-object v3, v0, Lx/s;->a:Ljava/lang/Exception;

    .line 250
    .line 251
    iput-wide v4, v0, Lx/s;->b:J

    .line 252
    .line 253
    iput-wide v4, v0, Lx/s;->c:J

    .line 254
    .line 255
    iput-wide v1, p0, Lx/v;->g0:J

    .line 256
    .line 257
    iput-wide v1, p0, Lx/v;->h0:J

    .line 258
    .line 259
    iget-object v0, p0, Lx/v;->i0:Landroid/os/Handler;

    .line 260
    .line 261
    if-eqz v0, :cond_6

    .line 262
    .line 263
    invoke-virtual {v0, v3}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 264
    .line 265
    .line 266
    :cond_6
    return-void
.end method

.method public final h(Lo/n;)Lx/f;
    .locals 8

    .line 1
    iget-boolean v0, p0, Lx/v;->d0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lx/f;->d:Lx/f;

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    iget-object v0, p0, Lx/v;->z:Lo/c;

    .line 9
    .line 10
    iget-object v1, p0, Lx/v;->o:Ll1/n;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    iget v2, p1, Lo/n;->D:I

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    sget v3, Lr/w;->a:I

    .line 24
    .line 25
    const/16 v4, 0x1d

    .line 26
    .line 27
    if-lt v3, v4, :cond_d

    .line 28
    .line 29
    const/4 v4, -0x1

    .line 30
    if-ne v2, v4, :cond_1

    .line 31
    .line 32
    goto/16 :goto_4

    .line 33
    .line 34
    :cond_1
    iget-object v4, v1, Ll1/n;->j:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v4, Landroid/content/Context;

    .line 37
    .line 38
    iget-object v5, v1, Ll1/n;->k:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v5, Ljava/lang/Boolean;

    .line 41
    .line 42
    const/4 v6, 0x0

    .line 43
    const/4 v7, 0x1

    .line 44
    if-eqz v5, :cond_2

    .line 45
    .line 46
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    if-eqz v4, :cond_5

    .line 52
    .line 53
    const-string v5, "audio"

    .line 54
    .line 55
    invoke-virtual {v4, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    check-cast v4, Landroid/media/AudioManager;

    .line 60
    .line 61
    if-eqz v4, :cond_4

    .line 62
    .line 63
    const-string v5, "offloadVariableRateSupported"

    .line 64
    .line 65
    invoke-virtual {v4, v5}, Landroid/media/AudioManager;->getParameters(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    if-eqz v4, :cond_3

    .line 70
    .line 71
    const-string v5, "offloadVariableRateSupported=1"

    .line 72
    .line 73
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    if-eqz v4, :cond_3

    .line 78
    .line 79
    move v4, v7

    .line 80
    goto :goto_0

    .line 81
    :cond_3
    move v4, v6

    .line 82
    :goto_0
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    iput-object v4, v1, Ll1/n;->k:Ljava/lang/Object;

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_4
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 90
    .line 91
    iput-object v4, v1, Ll1/n;->k:Ljava/lang/Object;

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_5
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 95
    .line 96
    iput-object v4, v1, Ll1/n;->k:Ljava/lang/Object;

    .line 97
    .line 98
    :goto_1
    iget-object v1, v1, Ll1/n;->k:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v1, Ljava/lang/Boolean;

    .line 101
    .line 102
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    :goto_2
    iget-object v4, p1, Lo/n;->n:Ljava/lang/String;

    .line 107
    .line 108
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    iget-object v5, p1, Lo/n;->k:Ljava/lang/String;

    .line 112
    .line 113
    invoke-static {v4, v5}, Lo/C;->c(Ljava/lang/String;Ljava/lang/String;)I

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    if-eqz v4, :cond_c

    .line 118
    .line 119
    invoke-static {v4}, Lr/w;->o(I)I

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    if-ge v3, v5, :cond_6

    .line 124
    .line 125
    goto :goto_3

    .line 126
    :cond_6
    iget p1, p1, Lo/n;->C:I

    .line 127
    .line 128
    invoke-static {p1}, Lr/w;->q(I)I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    if-nez p1, :cond_7

    .line 133
    .line 134
    sget-object p1, Lx/f;->d:Lx/f;

    .line 135
    .line 136
    return-object p1

    .line 137
    :cond_7
    :try_start_0
    invoke-static {v2, p1, v4}, Lr/w;->p(III)Landroid/media/AudioFormat;

    .line 138
    .line 139
    .line 140
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 141
    const/16 v2, 0x1f

    .line 142
    .line 143
    if-lt v3, v2, :cond_a

    .line 144
    .line 145
    invoke-virtual {v0}, Lo/c;->a()Le1/b;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    iget-object v0, v0, Le1/b;->k:Ljava/lang/Object;

    .line 150
    .line 151
    check-cast v0, Landroid/media/AudioAttributes;

    .line 152
    .line 153
    invoke-static {p1, v0}, Lw/g;->a(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;)I

    .line 154
    .line 155
    .line 156
    move-result p1

    .line 157
    if-nez p1, :cond_8

    .line 158
    .line 159
    sget-object p1, Lx/f;->d:Lx/f;

    .line 160
    .line 161
    return-object p1

    .line 162
    :cond_8
    new-instance v0, Ln0/c;

    .line 163
    .line 164
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 165
    .line 166
    .line 167
    const/16 v2, 0x20

    .line 168
    .line 169
    if-le v3, v2, :cond_9

    .line 170
    .line 171
    const/4 v2, 0x2

    .line 172
    if-ne p1, v2, :cond_9

    .line 173
    .line 174
    move v6, v7

    .line 175
    :cond_9
    iput-boolean v7, v0, Ln0/c;->a:Z

    .line 176
    .line 177
    iput-boolean v6, v0, Ln0/c;->b:Z

    .line 178
    .line 179
    iput-boolean v1, v0, Ln0/c;->c:Z

    .line 180
    .line 181
    invoke-virtual {v0}, Ln0/c;->a()Lx/f;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    return-object p1

    .line 186
    :cond_a
    invoke-virtual {v0}, Lo/c;->a()Le1/b;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    iget-object v0, v0, Le1/b;->k:Ljava/lang/Object;

    .line 191
    .line 192
    check-cast v0, Landroid/media/AudioAttributes;

    .line 193
    .line 194
    invoke-static {p1, v0}, Lio/flutter/plugin/platform/o;->w(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;)Z

    .line 195
    .line 196
    .line 197
    move-result p1

    .line 198
    if-nez p1, :cond_b

    .line 199
    .line 200
    sget-object p1, Lx/f;->d:Lx/f;

    .line 201
    .line 202
    return-object p1

    .line 203
    :cond_b
    new-instance p1, Ln0/c;

    .line 204
    .line 205
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 206
    .line 207
    .line 208
    iput-boolean v7, p1, Ln0/c;->a:Z

    .line 209
    .line 210
    iput-boolean v1, p1, Ln0/c;->c:Z

    .line 211
    .line 212
    invoke-virtual {p1}, Ln0/c;->a()Lx/f;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    return-object p1

    .line 217
    :catch_0
    sget-object p1, Lx/f;->d:Lx/f;

    .line 218
    .line 219
    return-object p1

    .line 220
    :cond_c
    :goto_3
    sget-object p1, Lx/f;->d:Lx/f;

    .line 221
    .line 222
    return-object p1

    .line 223
    :cond_d
    :goto_4
    sget-object p1, Lx/f;->d:Lx/f;

    .line 224
    .line 225
    return-object p1
.end method

.method public final i(Lo/n;)I
    .locals 4

    .line 1
    invoke-virtual {p0}, Lx/v;->q()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lo/n;->n:Ljava/lang/String;

    .line 5
    .line 6
    iget v1, p1, Lo/n;->E:I

    .line 7
    .line 8
    const-string v2, "audio/raw"

    .line 9
    .line 10
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x2

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-static {v1}, Lr/w;->F(I)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    const-string p1, "DefaultAudioSink"

    .line 25
    .line 26
    const-string v0, "Invalid PCM encoding: "

    .line 27
    .line 28
    invoke-static {v1, v0, p1}, LB/z;->k(ILjava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return v2

    .line 32
    :cond_0
    if-eq v1, v3, :cond_2

    .line 33
    .line 34
    const/4 p1, 0x1

    .line 35
    return p1

    .line 36
    :cond_1
    iget-object v0, p0, Lx/v;->w:Lx/b;

    .line 37
    .line 38
    iget-object v1, p0, Lx/v;->z:Lo/c;

    .line 39
    .line 40
    invoke-virtual {v0, v1, p1}, Lx/b;->d(Lo/c;Lo/n;)Landroid/util/Pair;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-eqz p1, :cond_3

    .line 45
    .line 46
    :cond_2
    return v3

    .line 47
    :cond_3
    return v2
.end method

.method public final j()J
    .locals 5

    .line 1
    iget-object v0, p0, Lx/v;->t:Lx/p;

    .line 2
    .line 3
    iget v1, v0, Lx/p;->c:I

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    iget-wide v1, p0, Lx/v;->G:J

    .line 8
    .line 9
    iget v0, v0, Lx/p;->b:I

    .line 10
    .line 11
    int-to-long v3, v0

    .line 12
    div-long/2addr v1, v3

    .line 13
    return-wide v1

    .line 14
    :cond_0
    iget-wide v0, p0, Lx/v;->H:J

    .line 15
    .line 16
    return-wide v0
.end method

.method public final k()J
    .locals 7

    .line 1
    iget-object v0, p0, Lx/v;->t:Lx/p;

    .line 2
    .line 3
    iget v1, v0, Lx/p;->c:I

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    iget-wide v1, p0, Lx/v;->I:J

    .line 8
    .line 9
    iget v0, v0, Lx/p;->d:I

    .line 10
    .line 11
    int-to-long v3, v0

    .line 12
    sget v0, Lr/w;->a:I

    .line 13
    .line 14
    add-long/2addr v1, v3

    .line 15
    const-wide/16 v5, 0x1

    .line 16
    .line 17
    sub-long/2addr v1, v5

    .line 18
    div-long/2addr v1, v3

    .line 19
    return-wide v1

    .line 20
    :cond_0
    iget-wide v0, p0, Lx/v;->J:J

    .line 21
    .line 22
    return-wide v0
.end method

.method public final l(JLjava/nio/ByteBuffer;I)Z
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-wide/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v0, p3

    .line 6
    .line 7
    move/from16 v4, p4

    .line 8
    .line 9
    iget-object v5, v1, Lx/v;->P:Ljava/nio/ByteBuffer;

    .line 10
    .line 11
    const/4 v6, 0x1

    .line 12
    const/4 v7, 0x0

    .line 13
    if-eqz v5, :cond_1

    .line 14
    .line 15
    if-ne v0, v5, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v5, v7

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    move v5, v6

    .line 21
    :goto_1
    invoke-static {v5}, Lr/k;->c(Z)V

    .line 22
    .line 23
    .line 24
    iget-object v5, v1, Lx/v;->s:Lx/p;

    .line 25
    .line 26
    const/4 v8, 0x3

    .line 27
    iget-object v9, v1, Lx/v;->g:Lx/n;

    .line 28
    .line 29
    const/4 v10, 0x0

    .line 30
    if-eqz v5, :cond_7

    .line 31
    .line 32
    invoke-virtual {v1}, Lx/v;->f()Z

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    if-nez v5, :cond_2

    .line 37
    .line 38
    :goto_2
    move/from16 v21, v7

    .line 39
    .line 40
    goto/16 :goto_1c

    .line 41
    .line 42
    :cond_2
    iget-object v5, v1, Lx/v;->s:Lx/p;

    .line 43
    .line 44
    iget-object v11, v1, Lx/v;->t:Lx/p;

    .line 45
    .line 46
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    iget v12, v11, Lx/p;->c:I

    .line 50
    .line 51
    iget v13, v5, Lx/p;->c:I

    .line 52
    .line 53
    if-ne v12, v13, :cond_4

    .line 54
    .line 55
    iget v12, v11, Lx/p;->g:I

    .line 56
    .line 57
    iget v13, v5, Lx/p;->g:I

    .line 58
    .line 59
    if-ne v12, v13, :cond_4

    .line 60
    .line 61
    iget v12, v11, Lx/p;->e:I

    .line 62
    .line 63
    iget v13, v5, Lx/p;->e:I

    .line 64
    .line 65
    if-ne v12, v13, :cond_4

    .line 66
    .line 67
    iget v12, v11, Lx/p;->f:I

    .line 68
    .line 69
    iget v13, v5, Lx/p;->f:I

    .line 70
    .line 71
    if-ne v12, v13, :cond_4

    .line 72
    .line 73
    iget v12, v11, Lx/p;->d:I

    .line 74
    .line 75
    iget v13, v5, Lx/p;->d:I

    .line 76
    .line 77
    if-ne v12, v13, :cond_4

    .line 78
    .line 79
    iget-boolean v12, v11, Lx/p;->j:Z

    .line 80
    .line 81
    iget-boolean v13, v5, Lx/p;->j:Z

    .line 82
    .line 83
    if-ne v12, v13, :cond_4

    .line 84
    .line 85
    iget-boolean v11, v11, Lx/p;->k:Z

    .line 86
    .line 87
    iget-boolean v5, v5, Lx/p;->k:Z

    .line 88
    .line 89
    if-ne v11, v5, :cond_4

    .line 90
    .line 91
    iget-object v5, v1, Lx/v;->s:Lx/p;

    .line 92
    .line 93
    iput-object v5, v1, Lx/v;->t:Lx/p;

    .line 94
    .line 95
    iput-object v10, v1, Lx/v;->s:Lx/p;

    .line 96
    .line 97
    iget-object v5, v1, Lx/v;->v:Landroid/media/AudioTrack;

    .line 98
    .line 99
    if-eqz v5, :cond_6

    .line 100
    .line 101
    invoke-static {v5}, Lx/v;->p(Landroid/media/AudioTrack;)Z

    .line 102
    .line 103
    .line 104
    move-result v5

    .line 105
    if-eqz v5, :cond_6

    .line 106
    .line 107
    iget-object v5, v1, Lx/v;->t:Lx/p;

    .line 108
    .line 109
    iget-boolean v5, v5, Lx/p;->k:Z

    .line 110
    .line 111
    if-eqz v5, :cond_6

    .line 112
    .line 113
    iget-object v5, v1, Lx/v;->v:Landroid/media/AudioTrack;

    .line 114
    .line 115
    invoke-virtual {v5}, Landroid/media/AudioTrack;->getPlayState()I

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    if-ne v5, v8, :cond_3

    .line 120
    .line 121
    iget-object v5, v1, Lx/v;->v:Landroid/media/AudioTrack;

    .line 122
    .line 123
    invoke-static {v5}, Lio/flutter/plugin/platform/o;->k(Landroid/media/AudioTrack;)V

    .line 124
    .line 125
    .line 126
    iput-boolean v6, v9, Lx/n;->G:Z

    .line 127
    .line 128
    iget-object v5, v9, Lx/n;->e:Lx/m;

    .line 129
    .line 130
    if-eqz v5, :cond_3

    .line 131
    .line 132
    iget-object v5, v5, Lx/m;->a:Lx/l;

    .line 133
    .line 134
    if-eqz v5, :cond_3

    .line 135
    .line 136
    iput-boolean v6, v5, Lx/l;->f:Z

    .line 137
    .line 138
    :cond_3
    iget-object v5, v1, Lx/v;->v:Landroid/media/AudioTrack;

    .line 139
    .line 140
    iget-object v11, v1, Lx/v;->t:Lx/p;

    .line 141
    .line 142
    iget-object v11, v11, Lx/p;->a:Lo/n;

    .line 143
    .line 144
    iget v12, v11, Lo/n;->F:I

    .line 145
    .line 146
    iget v11, v11, Lo/n;->G:I

    .line 147
    .line 148
    invoke-static {v5, v12, v11}, Lio/flutter/plugin/platform/o;->l(Landroid/media/AudioTrack;II)V

    .line 149
    .line 150
    .line 151
    iput-boolean v6, v1, Lx/v;->e0:Z

    .line 152
    .line 153
    goto :goto_3

    .line 154
    :cond_4
    invoke-virtual {v1}, Lx/v;->s()V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v1}, Lx/v;->m()Z

    .line 158
    .line 159
    .line 160
    move-result v5

    .line 161
    if-eqz v5, :cond_5

    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_5
    invoke-virtual {v1}, Lx/v;->g()V

    .line 165
    .line 166
    .line 167
    :cond_6
    :goto_3
    invoke-virtual/range {p0 .. p2}, Lx/v;->a(J)V

    .line 168
    .line 169
    .line 170
    :cond_7
    invoke-virtual {v1}, Lx/v;->o()Z

    .line 171
    .line 172
    .line 173
    move-result v5

    .line 174
    iget-object v11, v1, Lx/v;->l:Lx/s;

    .line 175
    .line 176
    if-nez v5, :cond_9

    .line 177
    .line 178
    :try_start_0
    invoke-virtual {v1}, Lx/v;->n()Z

    .line 179
    .line 180
    .line 181
    move-result v5
    :try_end_0
    .catch Lx/j; {:try_start_0 .. :try_end_0} :catch_0

    .line 182
    if-nez v5, :cond_9

    .line 183
    .line 184
    goto/16 :goto_2

    .line 185
    .line 186
    :catch_0
    move-exception v0

    .line 187
    iget-boolean v2, v0, Lx/j;->k:Z

    .line 188
    .line 189
    if-nez v2, :cond_8

    .line 190
    .line 191
    invoke-virtual {v11, v0}, Lx/s;->a(Ljava/lang/Exception;)V

    .line 192
    .line 193
    .line 194
    return v7

    .line 195
    :cond_8
    throw v0

    .line 196
    :cond_9
    iput-object v10, v11, Lx/s;->a:Ljava/lang/Exception;

    .line 197
    .line 198
    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    iput-wide v12, v11, Lx/s;->b:J

    .line 204
    .line 205
    iput-wide v12, v11, Lx/s;->c:J

    .line 206
    .line 207
    iget-boolean v5, v1, Lx/v;->M:Z

    .line 208
    .line 209
    const-wide/16 v14, 0x0

    .line 210
    .line 211
    move-wide/from16 v16, v12

    .line 212
    .line 213
    if-eqz v5, :cond_b

    .line 214
    .line 215
    invoke-static {v14, v15, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 216
    .line 217
    .line 218
    move-result-wide v12

    .line 219
    iput-wide v12, v1, Lx/v;->N:J

    .line 220
    .line 221
    iput-boolean v7, v1, Lx/v;->L:Z

    .line 222
    .line 223
    iput-boolean v7, v1, Lx/v;->M:Z

    .line 224
    .line 225
    invoke-virtual {v1}, Lx/v;->x()Z

    .line 226
    .line 227
    .line 228
    move-result v5

    .line 229
    if-eqz v5, :cond_a

    .line 230
    .line 231
    invoke-virtual {v1}, Lx/v;->v()V

    .line 232
    .line 233
    .line 234
    :cond_a
    invoke-virtual/range {p0 .. p2}, Lx/v;->a(J)V

    .line 235
    .line 236
    .line 237
    iget-boolean v5, v1, Lx/v;->V:Z

    .line 238
    .line 239
    if-eqz v5, :cond_b

    .line 240
    .line 241
    invoke-virtual {v1}, Lx/v;->r()V

    .line 242
    .line 243
    .line 244
    :cond_b
    invoke-virtual {v1}, Lx/v;->k()J

    .line 245
    .line 246
    .line 247
    move-result-wide v11

    .line 248
    iget-object v5, v9, Lx/n;->c:Landroid/media/AudioTrack;

    .line 249
    .line 250
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 251
    .line 252
    .line 253
    invoke-virtual {v5}, Landroid/media/AudioTrack;->getPlayState()I

    .line 254
    .line 255
    .line 256
    move-result v5

    .line 257
    iget-boolean v13, v9, Lx/n;->g:Z

    .line 258
    .line 259
    move-wide/from16 v18, v14

    .line 260
    .line 261
    const/4 v14, 0x2

    .line 262
    if-eqz v13, :cond_d

    .line 263
    .line 264
    if-ne v5, v14, :cond_c

    .line 265
    .line 266
    iput-boolean v7, v9, Lx/n;->o:Z

    .line 267
    .line 268
    return v7

    .line 269
    :cond_c
    if-ne v5, v6, :cond_d

    .line 270
    .line 271
    invoke-virtual {v9}, Lx/n;->b()J

    .line 272
    .line 273
    .line 274
    move-result-wide v20

    .line 275
    cmp-long v13, v20, v18

    .line 276
    .line 277
    if-nez v13, :cond_d

    .line 278
    .line 279
    goto/16 :goto_2

    .line 280
    .line 281
    :cond_d
    iget-boolean v13, v9, Lx/n;->o:Z

    .line 282
    .line 283
    invoke-virtual {v9, v11, v12}, Lx/n;->c(J)Z

    .line 284
    .line 285
    .line 286
    move-result v11

    .line 287
    iput-boolean v11, v9, Lx/n;->o:Z

    .line 288
    .line 289
    if-eqz v13, :cond_e

    .line 290
    .line 291
    if-nez v11, :cond_e

    .line 292
    .line 293
    if-eq v5, v6, :cond_e

    .line 294
    .line 295
    iget-object v5, v9, Lx/n;->a:Le1/b;

    .line 296
    .line 297
    iget v11, v9, Lx/n;->d:I

    .line 298
    .line 299
    iget-wide v12, v9, Lx/n;->h:J

    .line 300
    .line 301
    invoke-static {v12, v13}, Lr/w;->V(J)J

    .line 302
    .line 303
    .line 304
    move-result-wide v23

    .line 305
    iget-object v5, v5, Le1/b;->k:Ljava/lang/Object;

    .line 306
    .line 307
    check-cast v5, Lx/v;

    .line 308
    .line 309
    iget-object v12, v5, Lx/v;->r:Lx/x;

    .line 310
    .line 311
    if-eqz v12, :cond_e

    .line 312
    .line 313
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 314
    .line 315
    .line 316
    move-result-wide v12

    .line 317
    move/from16 v22, v11

    .line 318
    .line 319
    iget-wide v10, v5, Lx/v;->c0:J

    .line 320
    .line 321
    sub-long v25, v12, v10

    .line 322
    .line 323
    iget-object v5, v5, Lx/v;->r:Lx/x;

    .line 324
    .line 325
    iget-object v5, v5, Lx/x;->j:Ljava/lang/Object;

    .line 326
    .line 327
    check-cast v5, Lx/y;

    .line 328
    .line 329
    iget-object v5, v5, Lx/y;->M0:LR/y;

    .line 330
    .line 331
    iget-object v10, v5, LR/y;->a:Landroid/os/Handler;

    .line 332
    .line 333
    if-eqz v10, :cond_e

    .line 334
    .line 335
    new-instance v20, Lx/g;

    .line 336
    .line 337
    move-object/from16 v21, v5

    .line 338
    .line 339
    invoke-direct/range {v20 .. v26}, Lx/g;-><init>(LR/y;IJJ)V

    .line 340
    .line 341
    .line 342
    move-object/from16 v5, v20

    .line 343
    .line 344
    invoke-virtual {v10, v5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 345
    .line 346
    .line 347
    :cond_e
    iget-object v5, v1, Lx/v;->P:Ljava/nio/ByteBuffer;

    .line 348
    .line 349
    if-nez v5, :cond_38

    .line 350
    .line 351
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->order()Ljava/nio/ByteOrder;

    .line 352
    .line 353
    .line 354
    move-result-object v5

    .line 355
    sget-object v10, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 356
    .line 357
    if-ne v5, v10, :cond_f

    .line 358
    .line 359
    move v5, v6

    .line 360
    goto :goto_4

    .line 361
    :cond_f
    move v5, v7

    .line 362
    :goto_4
    invoke-static {v5}, Lr/k;->c(Z)V

    .line 363
    .line 364
    .line 365
    invoke-virtual {v0}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 366
    .line 367
    .line 368
    move-result v5

    .line 369
    if-nez v5, :cond_10

    .line 370
    .line 371
    goto/16 :goto_19

    .line 372
    .line 373
    :cond_10
    iget-object v5, v1, Lx/v;->t:Lx/p;

    .line 374
    .line 375
    iget v10, v5, Lx/p;->c:I

    .line 376
    .line 377
    if-eqz v10, :cond_2f

    .line 378
    .line 379
    iget v10, v1, Lx/v;->K:I

    .line 380
    .line 381
    if-nez v10, :cond_2f

    .line 382
    .line 383
    iget v5, v5, Lx/p;->g:I

    .line 384
    .line 385
    const/16 v10, 0x14

    .line 386
    .line 387
    const/4 v11, 0x5

    .line 388
    if-eq v5, v10, :cond_2a

    .line 389
    .line 390
    const/16 v10, 0x1e

    .line 391
    .line 392
    const/4 v12, -0x2

    .line 393
    const/4 v13, -0x1

    .line 394
    if-eq v5, v10, :cond_22

    .line 395
    .line 396
    const/16 v10, 0xa

    .line 397
    .line 398
    packed-switch v5, :pswitch_data_0

    .line 399
    .line 400
    .line 401
    const/16 v14, 0x10

    .line 402
    .line 403
    packed-switch v5, :pswitch_data_1

    .line 404
    .line 405
    .line 406
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 407
    .line 408
    const-string v2, "Unexpected audio encoding: "

    .line 409
    .line 410
    invoke-static {v2, v5}, LB/z;->h(Ljava/lang/String;I)Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v2

    .line 414
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    throw v0

    .line 418
    :pswitch_0
    new-array v5, v14, [B

    .line 419
    .line 420
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 421
    .line 422
    .line 423
    move-result v8

    .line 424
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 425
    .line 426
    .line 427
    invoke-virtual {v0, v8}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 428
    .line 429
    .line 430
    new-instance v8, LT/K;

    .line 431
    .line 432
    invoke-direct {v8, v5, v14}, LT/K;-><init>([BI)V

    .line 433
    .line 434
    .line 435
    invoke-static {v8}, LT/b;->o(LT/K;)LR/e;

    .line 436
    .line 437
    .line 438
    move-result-object v5

    .line 439
    iget v13, v5, LR/e;->c:I

    .line 440
    .line 441
    goto/16 :goto_18

    .line 442
    .line 443
    :cond_11
    :goto_5
    :pswitch_1
    const/16 v13, 0x400

    .line 444
    .line 445
    goto/16 :goto_18

    .line 446
    .line 447
    :pswitch_2
    const/16 v13, 0x200

    .line 448
    .line 449
    goto/16 :goto_18

    .line 450
    .line 451
    :pswitch_3
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 452
    .line 453
    .line 454
    move-result v5

    .line 455
    invoke-virtual {v0}, Ljava/nio/Buffer;->limit()I

    .line 456
    .line 457
    .line 458
    move-result v8

    .line 459
    sub-int/2addr v8, v10

    .line 460
    move v10, v5

    .line 461
    :goto_6
    if-gt v10, v8, :cond_14

    .line 462
    .line 463
    add-int/lit8 v11, v10, 0x4

    .line 464
    .line 465
    invoke-virtual {v0, v11}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 466
    .line 467
    .line 468
    move-result v11

    .line 469
    move/from16 v21, v14

    .line 470
    .line 471
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->order()Ljava/nio/ByteOrder;

    .line 472
    .line 473
    .line 474
    move-result-object v14

    .line 475
    sget-object v15, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 476
    .line 477
    if-ne v14, v15, :cond_12

    .line 478
    .line 479
    goto :goto_7

    .line 480
    :cond_12
    invoke-static {v11}, Ljava/lang/Integer;->reverseBytes(I)I

    .line 481
    .line 482
    .line 483
    move-result v11

    .line 484
    :goto_7
    and-int/2addr v11, v12

    .line 485
    const v14, -0x78d9046

    .line 486
    .line 487
    .line 488
    if-ne v11, v14, :cond_13

    .line 489
    .line 490
    sub-int/2addr v10, v5

    .line 491
    goto :goto_8

    .line 492
    :cond_13
    add-int/lit8 v10, v10, 0x1

    .line 493
    .line 494
    move/from16 v14, v21

    .line 495
    .line 496
    goto :goto_6

    .line 497
    :cond_14
    move/from16 v21, v14

    .line 498
    .line 499
    move v10, v13

    .line 500
    :goto_8
    if-ne v10, v13, :cond_15

    .line 501
    .line 502
    move v13, v7

    .line 503
    goto/16 :goto_18

    .line 504
    .line 505
    :cond_15
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 506
    .line 507
    .line 508
    move-result v5

    .line 509
    add-int/2addr v5, v10

    .line 510
    add-int/lit8 v5, v5, 0x7

    .line 511
    .line 512
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    .line 513
    .line 514
    .line 515
    move-result v5

    .line 516
    and-int/lit16 v5, v5, 0xff

    .line 517
    .line 518
    const/16 v8, 0xbb

    .line 519
    .line 520
    if-ne v5, v8, :cond_16

    .line 521
    .line 522
    move v5, v6

    .line 523
    goto :goto_9

    .line 524
    :cond_16
    move v5, v7

    .line 525
    :goto_9
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 526
    .line 527
    .line 528
    move-result v8

    .line 529
    add-int/2addr v8, v10

    .line 530
    if-eqz v5, :cond_17

    .line 531
    .line 532
    const/16 v5, 0x9

    .line 533
    .line 534
    goto :goto_a

    .line 535
    :cond_17
    const/16 v5, 0x8

    .line 536
    .line 537
    :goto_a
    add-int/2addr v8, v5

    .line 538
    invoke-virtual {v0, v8}, Ljava/nio/ByteBuffer;->get(I)B

    .line 539
    .line 540
    .line 541
    move-result v5

    .line 542
    shr-int/lit8 v5, v5, 0x4

    .line 543
    .line 544
    and-int/lit8 v5, v5, 0x7

    .line 545
    .line 546
    const/16 v8, 0x28

    .line 547
    .line 548
    shl-int v5, v8, v5

    .line 549
    .line 550
    mul-int/lit8 v13, v5, 0x10

    .line 551
    .line 552
    goto/16 :goto_18

    .line 553
    .line 554
    :pswitch_4
    const/16 v13, 0x800

    .line 555
    .line 556
    goto/16 :goto_18

    .line 557
    .line 558
    :pswitch_5
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 559
    .line 560
    .line 561
    move-result v5

    .line 562
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 563
    .line 564
    .line 565
    move-result v5

    .line 566
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->order()Ljava/nio/ByteOrder;

    .line 567
    .line 568
    .line 569
    move-result-object v11

    .line 570
    sget-object v12, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 571
    .line 572
    if-ne v11, v12, :cond_18

    .line 573
    .line 574
    goto :goto_b

    .line 575
    :cond_18
    invoke-static {v5}, Ljava/lang/Integer;->reverseBytes(I)I

    .line 576
    .line 577
    .line 578
    move-result v5

    .line 579
    :goto_b
    const/high16 v11, -0x200000

    .line 580
    .line 581
    and-int v12, v5, v11

    .line 582
    .line 583
    if-ne v12, v11, :cond_19

    .line 584
    .line 585
    ushr-int/lit8 v11, v5, 0x13

    .line 586
    .line 587
    and-int/2addr v11, v8

    .line 588
    if-ne v11, v6, :cond_1a

    .line 589
    .line 590
    :cond_19
    :goto_c
    move v5, v13

    .line 591
    goto :goto_d

    .line 592
    :cond_1a
    ushr-int/lit8 v12, v5, 0x11

    .line 593
    .line 594
    and-int/2addr v12, v8

    .line 595
    if-nez v12, :cond_1b

    .line 596
    .line 597
    goto :goto_c

    .line 598
    :cond_1b
    ushr-int/lit8 v15, v5, 0xc

    .line 599
    .line 600
    const/16 v7, 0xf

    .line 601
    .line 602
    and-int/2addr v15, v7

    .line 603
    ushr-int/2addr v5, v10

    .line 604
    and-int/2addr v5, v8

    .line 605
    if-eqz v15, :cond_19

    .line 606
    .line 607
    if-eq v15, v7, :cond_19

    .line 608
    .line 609
    if-ne v5, v8, :cond_1c

    .line 610
    .line 611
    goto :goto_c

    .line 612
    :cond_1c
    const/16 v5, 0x480

    .line 613
    .line 614
    if-eq v12, v6, :cond_1e

    .line 615
    .line 616
    if-eq v12, v14, :cond_20

    .line 617
    .line 618
    if-ne v12, v8, :cond_1d

    .line 619
    .line 620
    const/16 v5, 0x180

    .line 621
    .line 622
    goto :goto_d

    .line 623
    :cond_1d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 624
    .line 625
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 626
    .line 627
    .line 628
    throw v0

    .line 629
    :cond_1e
    if-ne v11, v8, :cond_1f

    .line 630
    .line 631
    goto :goto_d

    .line 632
    :cond_1f
    const/16 v5, 0x240

    .line 633
    .line 634
    :cond_20
    :goto_d
    if-eq v5, v13, :cond_21

    .line 635
    .line 636
    move v13, v5

    .line 637
    goto/16 :goto_18

    .line 638
    .line 639
    :cond_21
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 640
    .line 641
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 642
    .line 643
    .line 644
    throw v0

    .line 645
    :cond_22
    :pswitch_6
    move v5, v7

    .line 646
    goto :goto_f

    .line 647
    :pswitch_7
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 648
    .line 649
    .line 650
    move-result v5

    .line 651
    add-int/2addr v5, v11

    .line 652
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    .line 653
    .line 654
    .line 655
    move-result v5

    .line 656
    and-int/lit16 v5, v5, 0xf8

    .line 657
    .line 658
    shr-int/2addr v5, v8

    .line 659
    if-le v5, v10, :cond_24

    .line 660
    .line 661
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 662
    .line 663
    .line 664
    move-result v5

    .line 665
    add-int/lit8 v5, v5, 0x4

    .line 666
    .line 667
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    .line 668
    .line 669
    .line 670
    move-result v5

    .line 671
    and-int/lit16 v5, v5, 0xc0

    .line 672
    .line 673
    shr-int/lit8 v5, v5, 0x6

    .line 674
    .line 675
    if-ne v5, v8, :cond_23

    .line 676
    .line 677
    goto :goto_e

    .line 678
    :cond_23
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 679
    .line 680
    .line 681
    move-result v5

    .line 682
    add-int/lit8 v5, v5, 0x4

    .line 683
    .line 684
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    .line 685
    .line 686
    .line 687
    move-result v5

    .line 688
    and-int/lit8 v5, v5, 0x30

    .line 689
    .line 690
    shr-int/lit8 v8, v5, 0x4

    .line 691
    .line 692
    :goto_e
    sget-object v5, LT/b;->c:[I

    .line 693
    .line 694
    aget v5, v5, v8

    .line 695
    .line 696
    mul-int/lit16 v13, v5, 0x100

    .line 697
    .line 698
    goto/16 :goto_18

    .line 699
    .line 700
    :cond_24
    const/16 v13, 0x600

    .line 701
    .line 702
    goto/16 :goto_18

    .line 703
    .line 704
    :goto_f
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 705
    .line 706
    .line 707
    move-result v7

    .line 708
    const v8, -0xde4bec0

    .line 709
    .line 710
    .line 711
    if-eq v7, v8, :cond_11

    .line 712
    .line 713
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 714
    .line 715
    .line 716
    move-result v7

    .line 717
    const v8, -0x17bd3b8f

    .line 718
    .line 719
    .line 720
    if-ne v7, v8, :cond_25

    .line 721
    .line 722
    goto/16 :goto_5

    .line 723
    .line 724
    :cond_25
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 725
    .line 726
    .line 727
    move-result v7

    .line 728
    const v5, 0x25205864

    .line 729
    .line 730
    .line 731
    if-ne v7, v5, :cond_26

    .line 732
    .line 733
    const/16 v13, 0x1000

    .line 734
    .line 735
    goto/16 :goto_18

    .line 736
    .line 737
    :cond_26
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 738
    .line 739
    .line 740
    move-result v5

    .line 741
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    .line 742
    .line 743
    .line 744
    move-result v7

    .line 745
    if-eq v7, v12, :cond_29

    .line 746
    .line 747
    if-eq v7, v13, :cond_28

    .line 748
    .line 749
    const/16 v8, 0x1f

    .line 750
    .line 751
    if-eq v7, v8, :cond_27

    .line 752
    .line 753
    add-int/lit8 v7, v5, 0x4

    .line 754
    .line 755
    invoke-virtual {v0, v7}, Ljava/nio/ByteBuffer;->get(I)B

    .line 756
    .line 757
    .line 758
    move-result v7

    .line 759
    and-int/2addr v7, v6

    .line 760
    shl-int/lit8 v7, v7, 0x6

    .line 761
    .line 762
    add-int/2addr v5, v11

    .line 763
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    .line 764
    .line 765
    .line 766
    move-result v5

    .line 767
    :goto_10
    and-int/lit16 v5, v5, 0xfc

    .line 768
    .line 769
    :goto_11
    shr-int/2addr v5, v14

    .line 770
    or-int/2addr v5, v7

    .line 771
    goto :goto_13

    .line 772
    :cond_27
    add-int/lit8 v7, v5, 0x5

    .line 773
    .line 774
    invoke-virtual {v0, v7}, Ljava/nio/ByteBuffer;->get(I)B

    .line 775
    .line 776
    .line 777
    move-result v7

    .line 778
    and-int/lit8 v7, v7, 0x7

    .line 779
    .line 780
    shl-int/lit8 v7, v7, 0x4

    .line 781
    .line 782
    add-int/lit8 v5, v5, 0x6

    .line 783
    .line 784
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    .line 785
    .line 786
    .line 787
    move-result v5

    .line 788
    :goto_12
    and-int/lit8 v5, v5, 0x3c

    .line 789
    .line 790
    goto :goto_11

    .line 791
    :cond_28
    add-int/lit8 v7, v5, 0x4

    .line 792
    .line 793
    invoke-virtual {v0, v7}, Ljava/nio/ByteBuffer;->get(I)B

    .line 794
    .line 795
    .line 796
    move-result v7

    .line 797
    and-int/lit8 v7, v7, 0x7

    .line 798
    .line 799
    shl-int/lit8 v7, v7, 0x4

    .line 800
    .line 801
    add-int/lit8 v5, v5, 0x7

    .line 802
    .line 803
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    .line 804
    .line 805
    .line 806
    move-result v5

    .line 807
    goto :goto_12

    .line 808
    :cond_29
    add-int/lit8 v7, v5, 0x5

    .line 809
    .line 810
    invoke-virtual {v0, v7}, Ljava/nio/ByteBuffer;->get(I)B

    .line 811
    .line 812
    .line 813
    move-result v7

    .line 814
    and-int/2addr v7, v6

    .line 815
    shl-int/lit8 v7, v7, 0x6

    .line 816
    .line 817
    add-int/lit8 v5, v5, 0x4

    .line 818
    .line 819
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    .line 820
    .line 821
    .line 822
    move-result v5

    .line 823
    goto :goto_10

    .line 824
    :goto_13
    add-int/2addr v5, v6

    .line 825
    mul-int/lit8 v13, v5, 0x20

    .line 826
    .line 827
    goto :goto_18

    .line 828
    :cond_2a
    invoke-virtual {v0, v11}, Ljava/nio/ByteBuffer;->get(I)B

    .line 829
    .line 830
    .line 831
    move-result v5

    .line 832
    and-int/2addr v5, v14

    .line 833
    if-nez v5, :cond_2b

    .line 834
    .line 835
    const/4 v5, 0x0

    .line 836
    goto :goto_16

    .line 837
    :cond_2b
    const/16 v5, 0x1a

    .line 838
    .line 839
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    .line 840
    .line 841
    .line 842
    move-result v5

    .line 843
    const/16 v7, 0x1c

    .line 844
    .line 845
    move v10, v7

    .line 846
    const/4 v8, 0x0

    .line 847
    :goto_14
    if-ge v8, v5, :cond_2c

    .line 848
    .line 849
    add-int/lit8 v11, v8, 0x1b

    .line 850
    .line 851
    invoke-virtual {v0, v11}, Ljava/nio/ByteBuffer;->get(I)B

    .line 852
    .line 853
    .line 854
    move-result v11

    .line 855
    add-int/2addr v10, v11

    .line 856
    add-int/lit8 v8, v8, 0x1

    .line 857
    .line 858
    goto :goto_14

    .line 859
    :cond_2c
    add-int/lit8 v5, v10, 0x1a

    .line 860
    .line 861
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    .line 862
    .line 863
    .line 864
    move-result v5

    .line 865
    const/4 v8, 0x0

    .line 866
    :goto_15
    if-ge v8, v5, :cond_2d

    .line 867
    .line 868
    add-int/lit8 v11, v10, 0x1b

    .line 869
    .line 870
    add-int/2addr v11, v8

    .line 871
    invoke-virtual {v0, v11}, Ljava/nio/ByteBuffer;->get(I)B

    .line 872
    .line 873
    .line 874
    move-result v11

    .line 875
    add-int/2addr v7, v11

    .line 876
    add-int/lit8 v8, v8, 0x1

    .line 877
    .line 878
    goto :goto_15

    .line 879
    :cond_2d
    add-int v5, v10, v7

    .line 880
    .line 881
    :goto_16
    add-int/lit8 v7, v5, 0x1a

    .line 882
    .line 883
    invoke-virtual {v0, v7}, Ljava/nio/ByteBuffer;->get(I)B

    .line 884
    .line 885
    .line 886
    move-result v7

    .line 887
    add-int/lit8 v7, v7, 0x1b

    .line 888
    .line 889
    add-int/2addr v7, v5

    .line 890
    invoke-virtual {v0, v7}, Ljava/nio/ByteBuffer;->get(I)B

    .line 891
    .line 892
    .line 893
    move-result v5

    .line 894
    invoke-virtual {v0}, Ljava/nio/Buffer;->limit()I

    .line 895
    .line 896
    .line 897
    move-result v8

    .line 898
    sub-int/2addr v8, v7

    .line 899
    if-le v8, v6, :cond_2e

    .line 900
    .line 901
    add-int/2addr v7, v6

    .line 902
    invoke-virtual {v0, v7}, Ljava/nio/ByteBuffer;->get(I)B

    .line 903
    .line 904
    .line 905
    move-result v7

    .line 906
    goto :goto_17

    .line 907
    :cond_2e
    const/4 v7, 0x0

    .line 908
    :goto_17
    invoke-static {v5, v7}, LT/b;->l(BB)J

    .line 909
    .line 910
    .line 911
    move-result-wide v7

    .line 912
    const-wide/32 v10, 0xbb80

    .line 913
    .line 914
    .line 915
    mul-long/2addr v7, v10

    .line 916
    const-wide/32 v10, 0xf4240

    .line 917
    .line 918
    .line 919
    div-long/2addr v7, v10

    .line 920
    long-to-int v13, v7

    .line 921
    :goto_18
    iput v13, v1, Lx/v;->K:I

    .line 922
    .line 923
    if-nez v13, :cond_2f

    .line 924
    .line 925
    :goto_19
    return v6

    .line 926
    :cond_2f
    iget-object v5, v1, Lx/v;->A:Lx/q;

    .line 927
    .line 928
    if-eqz v5, :cond_32

    .line 929
    .line 930
    invoke-virtual {v1}, Lx/v;->f()Z

    .line 931
    .line 932
    .line 933
    move-result v5

    .line 934
    if-nez v5, :cond_31

    .line 935
    .line 936
    :cond_30
    :goto_1a
    const/16 v21, 0x0

    .line 937
    .line 938
    goto/16 :goto_1c

    .line 939
    .line 940
    :cond_31
    invoke-virtual/range {p0 .. p2}, Lx/v;->a(J)V

    .line 941
    .line 942
    .line 943
    const/4 v15, 0x0

    .line 944
    iput-object v15, v1, Lx/v;->A:Lx/q;

    .line 945
    .line 946
    :cond_32
    iget-wide v7, v1, Lx/v;->N:J

    .line 947
    .line 948
    iget-object v5, v1, Lx/v;->t:Lx/p;

    .line 949
    .line 950
    invoke-virtual {v1}, Lx/v;->j()J

    .line 951
    .line 952
    .line 953
    move-result-wide v10

    .line 954
    iget-object v12, v1, Lx/v;->d:Lx/C;

    .line 955
    .line 956
    iget-wide v12, v12, Lx/C;->o:J

    .line 957
    .line 958
    sub-long/2addr v10, v12

    .line 959
    iget-object v5, v5, Lx/p;->a:Lo/n;

    .line 960
    .line 961
    iget v5, v5, Lo/n;->D:I

    .line 962
    .line 963
    invoke-static {v10, v11, v5}, Lr/w;->P(JI)J

    .line 964
    .line 965
    .line 966
    move-result-wide v10

    .line 967
    add-long/2addr v10, v7

    .line 968
    iget-boolean v5, v1, Lx/v;->L:Z

    .line 969
    .line 970
    if-nez v5, :cond_34

    .line 971
    .line 972
    sub-long v7, v10, v2

    .line 973
    .line 974
    invoke-static {v7, v8}, Ljava/lang/Math;->abs(J)J

    .line 975
    .line 976
    .line 977
    move-result-wide v7

    .line 978
    const-wide/32 v12, 0x30d40

    .line 979
    .line 980
    .line 981
    cmp-long v5, v7, v12

    .line 982
    .line 983
    if-lez v5, :cond_34

    .line 984
    .line 985
    iget-object v5, v1, Lx/v;->r:Lx/x;

    .line 986
    .line 987
    if-eqz v5, :cond_33

    .line 988
    .line 989
    new-instance v7, LH0/i;

    .line 990
    .line 991
    new-instance v8, Ljava/lang/StringBuilder;

    .line 992
    .line 993
    const-string v12, "Unexpected audio track timestamp discontinuity: expected "

    .line 994
    .line 995
    invoke-direct {v8, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 996
    .line 997
    .line 998
    invoke-virtual {v8, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 999
    .line 1000
    .line 1001
    const-string v12, ", got "

    .line 1002
    .line 1003
    invoke-virtual {v8, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1004
    .line 1005
    .line 1006
    invoke-virtual {v8, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 1007
    .line 1008
    .line 1009
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1010
    .line 1011
    .line 1012
    move-result-object v8

    .line 1013
    invoke-direct {v7, v8}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 1014
    .line 1015
    .line 1016
    invoke-virtual {v5, v7}, Lx/x;->c(Ljava/lang/Exception;)V

    .line 1017
    .line 1018
    .line 1019
    :cond_33
    iput-boolean v6, v1, Lx/v;->L:Z

    .line 1020
    .line 1021
    :cond_34
    iget-boolean v5, v1, Lx/v;->L:Z

    .line 1022
    .line 1023
    if-eqz v5, :cond_36

    .line 1024
    .line 1025
    invoke-virtual {v1}, Lx/v;->f()Z

    .line 1026
    .line 1027
    .line 1028
    move-result v5

    .line 1029
    if-nez v5, :cond_35

    .line 1030
    .line 1031
    goto :goto_1a

    .line 1032
    :cond_35
    sub-long v7, v2, v10

    .line 1033
    .line 1034
    iget-wide v10, v1, Lx/v;->N:J

    .line 1035
    .line 1036
    add-long/2addr v10, v7

    .line 1037
    iput-wide v10, v1, Lx/v;->N:J

    .line 1038
    .line 1039
    const/4 v5, 0x0

    .line 1040
    iput-boolean v5, v1, Lx/v;->L:Z

    .line 1041
    .line 1042
    invoke-virtual/range {p0 .. p2}, Lx/v;->a(J)V

    .line 1043
    .line 1044
    .line 1045
    iget-object v5, v1, Lx/v;->r:Lx/x;

    .line 1046
    .line 1047
    if-eqz v5, :cond_36

    .line 1048
    .line 1049
    cmp-long v7, v7, v18

    .line 1050
    .line 1051
    if-eqz v7, :cond_36

    .line 1052
    .line 1053
    iget-object v5, v5, Lx/x;->j:Ljava/lang/Object;

    .line 1054
    .line 1055
    check-cast v5, Lx/y;

    .line 1056
    .line 1057
    iput-boolean v6, v5, Lx/y;->V0:Z

    .line 1058
    .line 1059
    :cond_36
    iget-object v5, v1, Lx/v;->t:Lx/p;

    .line 1060
    .line 1061
    iget v5, v5, Lx/p;->c:I

    .line 1062
    .line 1063
    if-nez v5, :cond_37

    .line 1064
    .line 1065
    iget-wide v7, v1, Lx/v;->G:J

    .line 1066
    .line 1067
    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    .line 1068
    .line 1069
    .line 1070
    move-result v5

    .line 1071
    int-to-long v10, v5

    .line 1072
    add-long/2addr v7, v10

    .line 1073
    iput-wide v7, v1, Lx/v;->G:J

    .line 1074
    .line 1075
    goto :goto_1b

    .line 1076
    :cond_37
    iget-wide v7, v1, Lx/v;->H:J

    .line 1077
    .line 1078
    iget v5, v1, Lx/v;->K:I

    .line 1079
    .line 1080
    int-to-long v10, v5

    .line 1081
    int-to-long v12, v4

    .line 1082
    mul-long/2addr v10, v12

    .line 1083
    add-long/2addr v10, v7

    .line 1084
    iput-wide v10, v1, Lx/v;->H:J

    .line 1085
    .line 1086
    :goto_1b
    iput-object v0, v1, Lx/v;->P:Ljava/nio/ByteBuffer;

    .line 1087
    .line 1088
    iput v4, v1, Lx/v;->Q:I

    .line 1089
    .line 1090
    :cond_38
    invoke-virtual/range {p0 .. p2}, Lx/v;->t(J)V

    .line 1091
    .line 1092
    .line 1093
    iget-object v0, v1, Lx/v;->P:Ljava/nio/ByteBuffer;

    .line 1094
    .line 1095
    invoke-virtual {v0}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 1096
    .line 1097
    .line 1098
    move-result v0

    .line 1099
    if-nez v0, :cond_39

    .line 1100
    .line 1101
    const/4 v15, 0x0

    .line 1102
    iput-object v15, v1, Lx/v;->P:Ljava/nio/ByteBuffer;

    .line 1103
    .line 1104
    const/4 v5, 0x0

    .line 1105
    iput v5, v1, Lx/v;->Q:I

    .line 1106
    .line 1107
    return v6

    .line 1108
    :cond_39
    invoke-virtual {v1}, Lx/v;->k()J

    .line 1109
    .line 1110
    .line 1111
    move-result-wide v2

    .line 1112
    iget-wide v4, v9, Lx/n;->y:J

    .line 1113
    .line 1114
    cmp-long v0, v4, v16

    .line 1115
    .line 1116
    if-eqz v0, :cond_30

    .line 1117
    .line 1118
    cmp-long v0, v2, v18

    .line 1119
    .line 1120
    if-lez v0, :cond_30

    .line 1121
    .line 1122
    iget-object v0, v9, Lx/n;->I:Lr/q;

    .line 1123
    .line 1124
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1125
    .line 1126
    .line 1127
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 1128
    .line 1129
    .line 1130
    move-result-wide v2

    .line 1131
    iget-wide v4, v9, Lx/n;->y:J

    .line 1132
    .line 1133
    sub-long/2addr v2, v4

    .line 1134
    const-wide/16 v4, 0xc8

    .line 1135
    .line 1136
    cmp-long v0, v2, v4

    .line 1137
    .line 1138
    if-ltz v0, :cond_30

    .line 1139
    .line 1140
    const-string v0, "DefaultAudioSink"

    .line 1141
    .line 1142
    const-string v2, "Resetting stalled audio track"

    .line 1143
    .line 1144
    invoke-static {v0, v2}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 1145
    .line 1146
    .line 1147
    invoke-virtual {v1}, Lx/v;->g()V

    .line 1148
    .line 1149
    .line 1150
    return v6

    .line 1151
    :goto_1c
    return v21

    .line 1152
    nop

    .line 1153
    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_7
        :pswitch_7
        :pswitch_6
        :pswitch_6
        :pswitch_5
        :pswitch_1
        :pswitch_4
        :pswitch_4
    .end packed-switch

    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
    :pswitch_data_1
    .packed-switch 0xe
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_7
    .end packed-switch
.end method

.method public final m()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lx/v;->o()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    sget v0, Lr/w;->a:I

    .line 8
    .line 9
    const/16 v1, 0x1d

    .line 10
    .line 11
    if-lt v0, v1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lx/v;->v:Landroid/media/AudioTrack;

    .line 14
    .line 15
    invoke-static {v0}, Lio/flutter/plugin/platform/o;->s(Landroid/media/AudioTrack;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-boolean v0, p0, Lx/v;->U:Z

    .line 22
    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lx/v;->g:Lx/n;

    .line 26
    .line 27
    invoke-virtual {p0}, Lx/v;->k()J

    .line 28
    .line 29
    .line 30
    move-result-wide v1

    .line 31
    invoke-virtual {v0, v1, v2}, Lx/n;->c(J)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    return v0

    .line 39
    :cond_1
    const/4 v0, 0x0

    .line 40
    return v0
.end method

.method public final n()Z
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lx/v;->l:Lx/s;

    .line 4
    .line 5
    iget-object v2, v0, Lx/s;->a:Ljava/lang/Exception;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    goto :goto_2

    .line 12
    :cond_0
    sget-object v2, Lx/v;->j0:Ljava/lang/Object;

    .line 13
    .line 14
    monitor-enter v2

    .line 15
    :try_start_0
    sget v5, Lx/v;->l0:I

    .line 16
    .line 17
    if-lez v5, :cond_1

    .line 18
    .line 19
    move v5, v4

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    move v5, v3

    .line 22
    :goto_0
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    if-eqz v5, :cond_2

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_2
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 27
    .line 28
    .line 29
    move-result-wide v5

    .line 30
    iget-wide v7, v0, Lx/s;->c:J

    .line 31
    .line 32
    cmp-long v0, v5, v7

    .line 33
    .line 34
    if-gez v0, :cond_3

    .line 35
    .line 36
    :goto_1
    return v3

    .line 37
    :cond_3
    :goto_2
    :try_start_1
    iget-object v0, v1, Lx/v;->t:Lx/p;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v0}, Lx/v;->c(Lx/p;)Landroid/media/AudioTrack;

    .line 43
    .line 44
    .line 45
    move-result-object v0
    :try_end_1
    .catch Lx/j; {:try_start_1 .. :try_end_1} :catch_0

    .line 46
    goto :goto_3

    .line 47
    :catch_0
    move-exception v0

    .line 48
    move-object v2, v0

    .line 49
    iget-object v0, v1, Lx/v;->t:Lx/p;

    .line 50
    .line 51
    iget v5, v0, Lx/p;->h:I

    .line 52
    .line 53
    const v6, 0xf4240

    .line 54
    .line 55
    .line 56
    if-le v5, v6, :cond_f

    .line 57
    .line 58
    new-instance v7, Lx/p;

    .line 59
    .line 60
    iget-object v8, v0, Lx/p;->a:Lo/n;

    .line 61
    .line 62
    iget v9, v0, Lx/p;->b:I

    .line 63
    .line 64
    iget v10, v0, Lx/p;->c:I

    .line 65
    .line 66
    iget v11, v0, Lx/p;->d:I

    .line 67
    .line 68
    iget v12, v0, Lx/p;->e:I

    .line 69
    .line 70
    iget v13, v0, Lx/p;->f:I

    .line 71
    .line 72
    iget v14, v0, Lx/p;->g:I

    .line 73
    .line 74
    iget-object v5, v0, Lx/p;->i:Lp/a;

    .line 75
    .line 76
    iget-boolean v6, v0, Lx/p;->j:Z

    .line 77
    .line 78
    iget-boolean v15, v0, Lx/p;->k:Z

    .line 79
    .line 80
    iget-boolean v0, v0, Lx/p;->l:Z

    .line 81
    .line 82
    move/from16 v18, v15

    .line 83
    .line 84
    const v15, 0xf4240

    .line 85
    .line 86
    .line 87
    move/from16 v19, v0

    .line 88
    .line 89
    move-object/from16 v16, v5

    .line 90
    .line 91
    move/from16 v17, v6

    .line 92
    .line 93
    invoke-direct/range {v7 .. v19}, Lx/p;-><init>(Lo/n;IIIIIIILp/a;ZZZ)V

    .line 94
    .line 95
    .line 96
    :try_start_2
    invoke-virtual {v1, v7}, Lx/v;->c(Lx/p;)Landroid/media/AudioTrack;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iput-object v7, v1, Lx/v;->t:Lx/p;
    :try_end_2
    .catch Lx/j; {:try_start_2 .. :try_end_2} :catch_1

    .line 101
    .line 102
    :goto_3
    iput-object v0, v1, Lx/v;->v:Landroid/media/AudioTrack;

    .line 103
    .line 104
    invoke-static {v0}, Lx/v;->p(Landroid/media/AudioTrack;)Z

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-eqz v0, :cond_5

    .line 109
    .line 110
    iget-object v0, v1, Lx/v;->v:Landroid/media/AudioTrack;

    .line 111
    .line 112
    iget-object v2, v1, Lx/v;->k:LC/p;

    .line 113
    .line 114
    if-nez v2, :cond_4

    .line 115
    .line 116
    new-instance v2, LC/p;

    .line 117
    .line 118
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 119
    .line 120
    .line 121
    iput-object v1, v2, LC/p;->l:Ljava/lang/Object;

    .line 122
    .line 123
    new-instance v5, Landroid/os/Handler;

    .line 124
    .line 125
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    invoke-direct {v5, v6}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 130
    .line 131
    .line 132
    iput-object v5, v2, LC/p;->j:Ljava/lang/Object;

    .line 133
    .line 134
    new-instance v5, Lx/u;

    .line 135
    .line 136
    invoke-direct {v5, v2}, Lx/u;-><init>(LC/p;)V

    .line 137
    .line 138
    .line 139
    iput-object v5, v2, LC/p;->k:Ljava/lang/Object;

    .line 140
    .line 141
    iput-object v2, v1, Lx/v;->k:LC/p;

    .line 142
    .line 143
    :cond_4
    iget-object v2, v1, Lx/v;->k:LC/p;

    .line 144
    .line 145
    iget-object v5, v2, LC/p;->j:Ljava/lang/Object;

    .line 146
    .line 147
    check-cast v5, Landroid/os/Handler;

    .line 148
    .line 149
    invoke-static {v5}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    new-instance v6, Lx/t;

    .line 153
    .line 154
    invoke-direct {v6, v5}, Lx/t;-><init>(Landroid/os/Handler;)V

    .line 155
    .line 156
    .line 157
    iget-object v2, v2, LC/p;->k:Ljava/lang/Object;

    .line 158
    .line 159
    check-cast v2, Lx/u;

    .line 160
    .line 161
    invoke-static {v0, v6, v2}, Lio/flutter/plugin/platform/o;->m(Landroid/media/AudioTrack;Lx/t;Lx/u;)V

    .line 162
    .line 163
    .line 164
    iget-object v0, v1, Lx/v;->t:Lx/p;

    .line 165
    .line 166
    iget-boolean v2, v0, Lx/p;->k:Z

    .line 167
    .line 168
    if-eqz v2, :cond_5

    .line 169
    .line 170
    iget-object v2, v1, Lx/v;->v:Landroid/media/AudioTrack;

    .line 171
    .line 172
    iget-object v0, v0, Lx/p;->a:Lo/n;

    .line 173
    .line 174
    iget v5, v0, Lo/n;->F:I

    .line 175
    .line 176
    iget v0, v0, Lo/n;->G:I

    .line 177
    .line 178
    invoke-static {v2, v5, v0}, Lio/flutter/plugin/platform/o;->l(Landroid/media/AudioTrack;II)V

    .line 179
    .line 180
    .line 181
    :cond_5
    sget v0, Lr/w;->a:I

    .line 182
    .line 183
    const/16 v2, 0x1f

    .line 184
    .line 185
    if-lt v0, v2, :cond_6

    .line 186
    .line 187
    iget-object v2, v1, Lx/v;->q:Lw/j;

    .line 188
    .line 189
    if-eqz v2, :cond_6

    .line 190
    .line 191
    iget-object v5, v1, Lx/v;->v:Landroid/media/AudioTrack;

    .line 192
    .line 193
    iget-object v2, v2, Lw/j;->b:Lw/i;

    .line 194
    .line 195
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 196
    .line 197
    .line 198
    iget-object v2, v2, Lw/i;->a:Landroid/media/metrics/LogSessionId;

    .line 199
    .line 200
    invoke-static {}, LE/s;->d()Landroid/media/metrics/LogSessionId;

    .line 201
    .line 202
    .line 203
    invoke-static {v2}, Lw/g;->r(Landroid/media/metrics/LogSessionId;)Z

    .line 204
    .line 205
    .line 206
    move-result v6

    .line 207
    if-nez v6, :cond_6

    .line 208
    .line 209
    invoke-static {v5, v2}, Lw/g;->l(Landroid/media/AudioTrack;Landroid/media/metrics/LogSessionId;)V

    .line 210
    .line 211
    .line 212
    :cond_6
    iget-object v2, v1, Lx/v;->v:Landroid/media/AudioTrack;

    .line 213
    .line 214
    invoke-virtual {v2}, Landroid/media/AudioTrack;->getAudioSessionId()I

    .line 215
    .line 216
    .line 217
    move-result v2

    .line 218
    iput v2, v1, Lx/v;->X:I

    .line 219
    .line 220
    iget-object v2, v1, Lx/v;->g:Lx/n;

    .line 221
    .line 222
    iget-object v5, v1, Lx/v;->v:Landroid/media/AudioTrack;

    .line 223
    .line 224
    iget-object v6, v1, Lx/v;->t:Lx/p;

    .line 225
    .line 226
    iget v7, v6, Lx/p;->c:I

    .line 227
    .line 228
    const/4 v8, 0x2

    .line 229
    if-ne v7, v8, :cond_7

    .line 230
    .line 231
    move v7, v4

    .line 232
    goto :goto_4

    .line 233
    :cond_7
    move v7, v3

    .line 234
    :goto_4
    iget v8, v6, Lx/p;->g:I

    .line 235
    .line 236
    iget v9, v6, Lx/p;->d:I

    .line 237
    .line 238
    iget v6, v6, Lx/p;->h:I

    .line 239
    .line 240
    iput-object v5, v2, Lx/n;->c:Landroid/media/AudioTrack;

    .line 241
    .line 242
    iput v6, v2, Lx/n;->d:I

    .line 243
    .line 244
    new-instance v10, Lx/m;

    .line 245
    .line 246
    invoke-direct {v10, v5}, Lx/m;-><init>(Landroid/media/AudioTrack;)V

    .line 247
    .line 248
    .line 249
    iput-object v10, v2, Lx/n;->e:Lx/m;

    .line 250
    .line 251
    invoke-virtual {v5}, Landroid/media/AudioTrack;->getSampleRate()I

    .line 252
    .line 253
    .line 254
    move-result v5

    .line 255
    iput v5, v2, Lx/n;->f:I

    .line 256
    .line 257
    const/16 v5, 0x17

    .line 258
    .line 259
    if-eqz v7, :cond_9

    .line 260
    .line 261
    if-ge v0, v5, :cond_9

    .line 262
    .line 263
    const/4 v7, 0x5

    .line 264
    if-eq v8, v7, :cond_8

    .line 265
    .line 266
    const/4 v7, 0x6

    .line 267
    if-ne v8, v7, :cond_9

    .line 268
    .line 269
    :cond_8
    move v7, v4

    .line 270
    goto :goto_5

    .line 271
    :cond_9
    move v7, v3

    .line 272
    :goto_5
    iput-boolean v7, v2, Lx/n;->g:Z

    .line 273
    .line 274
    invoke-static {v8}, Lr/w;->F(I)Z

    .line 275
    .line 276
    .line 277
    move-result v7

    .line 278
    iput-boolean v7, v2, Lx/n;->p:Z

    .line 279
    .line 280
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    if-eqz v7, :cond_a

    .line 286
    .line 287
    div-int/2addr v6, v9

    .line 288
    int-to-long v6, v6

    .line 289
    iget v8, v2, Lx/n;->f:I

    .line 290
    .line 291
    invoke-static {v6, v7, v8}, Lr/w;->P(JI)J

    .line 292
    .line 293
    .line 294
    move-result-wide v6

    .line 295
    goto :goto_6

    .line 296
    :cond_a
    move-wide v6, v10

    .line 297
    :goto_6
    iput-wide v6, v2, Lx/n;->h:J

    .line 298
    .line 299
    const-wide/16 v6, 0x0

    .line 300
    .line 301
    iput-wide v6, v2, Lx/n;->s:J

    .line 302
    .line 303
    iput-wide v6, v2, Lx/n;->t:J

    .line 304
    .line 305
    iput-boolean v3, v2, Lx/n;->G:Z

    .line 306
    .line 307
    iput-wide v6, v2, Lx/n;->H:J

    .line 308
    .line 309
    iput-wide v6, v2, Lx/n;->u:J

    .line 310
    .line 311
    iput-boolean v3, v2, Lx/n;->o:Z

    .line 312
    .line 313
    iput-wide v10, v2, Lx/n;->x:J

    .line 314
    .line 315
    iput-wide v10, v2, Lx/n;->y:J

    .line 316
    .line 317
    iput-wide v6, v2, Lx/n;->q:J

    .line 318
    .line 319
    iput-wide v6, v2, Lx/n;->n:J

    .line 320
    .line 321
    const/high16 v3, 0x3f800000    # 1.0f

    .line 322
    .line 323
    iput v3, v2, Lx/n;->i:F

    .line 324
    .line 325
    invoke-virtual {v1}, Lx/v;->o()Z

    .line 326
    .line 327
    .line 328
    move-result v2

    .line 329
    if-eqz v2, :cond_b

    .line 330
    .line 331
    iget-object v2, v1, Lx/v;->v:Landroid/media/AudioTrack;

    .line 332
    .line 333
    iget v3, v1, Lx/v;->O:F

    .line 334
    .line 335
    invoke-virtual {v2, v3}, Landroid/media/AudioTrack;->setVolume(F)I

    .line 336
    .line 337
    .line 338
    :cond_b
    iget-object v2, v1, Lx/v;->Y:Lo/d;

    .line 339
    .line 340
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 341
    .line 342
    .line 343
    iget-object v2, v1, Lx/v;->Z:Le1/b;

    .line 344
    .line 345
    if-eqz v2, :cond_c

    .line 346
    .line 347
    if-lt v0, v5, :cond_c

    .line 348
    .line 349
    iget-object v3, v1, Lx/v;->v:Landroid/media/AudioTrack;

    .line 350
    .line 351
    iget-object v2, v2, Le1/b;->k:Ljava/lang/Object;

    .line 352
    .line 353
    check-cast v2, Landroid/media/AudioDeviceInfo;

    .line 354
    .line 355
    invoke-virtual {v3, v2}, Landroid/media/AudioTrack;->setPreferredDevice(Landroid/media/AudioDeviceInfo;)Z

    .line 356
    .line 357
    .line 358
    iget-object v2, v1, Lx/v;->x:Lx/e;

    .line 359
    .line 360
    if-eqz v2, :cond_c

    .line 361
    .line 362
    iget-object v3, v1, Lx/v;->Z:Le1/b;

    .line 363
    .line 364
    iget-object v3, v3, Le1/b;->k:Ljava/lang/Object;

    .line 365
    .line 366
    check-cast v3, Landroid/media/AudioDeviceInfo;

    .line 367
    .line 368
    invoke-virtual {v2, v3}, Lx/e;->b(Landroid/media/AudioDeviceInfo;)V

    .line 369
    .line 370
    .line 371
    :cond_c
    const/16 v2, 0x18

    .line 372
    .line 373
    if-lt v0, v2, :cond_d

    .line 374
    .line 375
    iget-object v0, v1, Lx/v;->x:Lx/e;

    .line 376
    .line 377
    if-eqz v0, :cond_d

    .line 378
    .line 379
    new-instance v2, LC/p;

    .line 380
    .line 381
    iget-object v3, v1, Lx/v;->v:Landroid/media/AudioTrack;

    .line 382
    .line 383
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 384
    .line 385
    .line 386
    iput-object v3, v2, LC/p;->j:Ljava/lang/Object;

    .line 387
    .line 388
    iput-object v0, v2, LC/p;->k:Ljava/lang/Object;

    .line 389
    .line 390
    new-instance v0, Lx/r;

    .line 391
    .line 392
    invoke-direct {v0, v2}, Lx/r;-><init>(LC/p;)V

    .line 393
    .line 394
    .line 395
    iput-object v0, v2, LC/p;->l:Ljava/lang/Object;

    .line 396
    .line 397
    new-instance v0, Landroid/os/Handler;

    .line 398
    .line 399
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 400
    .line 401
    .line 402
    move-result-object v5

    .line 403
    invoke-direct {v0, v5}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 404
    .line 405
    .line 406
    iget-object v5, v2, LC/p;->l:Ljava/lang/Object;

    .line 407
    .line 408
    check-cast v5, Lx/r;

    .line 409
    .line 410
    invoke-virtual {v3, v5, v0}, Landroid/media/AudioTrack;->addOnRoutingChangedListener(Landroid/media/AudioRouting$OnRoutingChangedListener;Landroid/os/Handler;)V

    .line 411
    .line 412
    .line 413
    iput-object v2, v1, Lx/v;->y:LC/p;

    .line 414
    .line 415
    :cond_d
    iput-boolean v4, v1, Lx/v;->M:Z

    .line 416
    .line 417
    iget-object v0, v1, Lx/v;->r:Lx/x;

    .line 418
    .line 419
    if-eqz v0, :cond_e

    .line 420
    .line 421
    iget-object v2, v1, Lx/v;->t:Lx/p;

    .line 422
    .line 423
    invoke-virtual {v2}, Lx/p;->a()LT/d;

    .line 424
    .line 425
    .line 426
    move-result-object v2

    .line 427
    iget-object v0, v0, Lx/x;->j:Ljava/lang/Object;

    .line 428
    .line 429
    check-cast v0, Lx/y;

    .line 430
    .line 431
    iget-object v0, v0, Lx/y;->M0:LR/y;

    .line 432
    .line 433
    iget-object v3, v0, LR/y;->a:Landroid/os/Handler;

    .line 434
    .line 435
    if-eqz v3, :cond_e

    .line 436
    .line 437
    new-instance v5, Lx/g;

    .line 438
    .line 439
    const/4 v6, 0x1

    .line 440
    invoke-direct {v5, v0, v2, v6}, Lx/g;-><init>(LR/y;Ljava/lang/Object;I)V

    .line 441
    .line 442
    .line 443
    invoke-virtual {v3, v5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 444
    .line 445
    .line 446
    :cond_e
    return v4

    .line 447
    :catch_1
    move-exception v0

    .line 448
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 449
    .line 450
    .line 451
    :cond_f
    iget-object v0, v1, Lx/v;->t:Lx/p;

    .line 452
    .line 453
    iget v0, v0, Lx/p;->c:I

    .line 454
    .line 455
    if-ne v0, v4, :cond_10

    .line 456
    .line 457
    iput-boolean v4, v1, Lx/v;->d0:Z

    .line 458
    .line 459
    :cond_10
    throw v2

    .line 460
    :catchall_0
    move-exception v0

    .line 461
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 462
    throw v0
.end method

.method public final o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lx/v;->v:Landroid/media/AudioTrack;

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

.method public final q()V
    .locals 6

    .line 1
    iget-object v0, p0, Lx/v;->x:Lx/e;

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lx/v;->a:Landroid/content/Context;

    .line 6
    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iput-object v1, p0, Lx/v;->f0:Landroid/os/Looper;

    .line 14
    .line 15
    new-instance v1, Lx/e;

    .line 16
    .line 17
    new-instance v2, LE/w;

    .line 18
    .line 19
    const/16 v3, 0x18

    .line 20
    .line 21
    invoke-direct {v2, p0, v3}, LE/w;-><init>(Ljava/lang/Object;I)V

    .line 22
    .line 23
    .line 24
    iget-object v3, p0, Lx/v;->z:Lo/c;

    .line 25
    .line 26
    iget-object v4, p0, Lx/v;->Z:Le1/b;

    .line 27
    .line 28
    invoke-direct {v1, v0, v2, v3, v4}, Lx/e;-><init>(Landroid/content/Context;LE/w;Lo/c;Le1/b;)V

    .line 29
    .line 30
    .line 31
    iput-object v1, p0, Lx/v;->x:Lx/e;

    .line 32
    .line 33
    iget-boolean v0, v1, Lx/e;->j:Z

    .line 34
    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    iget-object v0, v1, Lx/e;->g:Lx/b;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 v0, 0x1

    .line 44
    iput-boolean v0, v1, Lx/e;->j:Z

    .line 45
    .line 46
    iget-object v0, v1, Lx/e;->f:Lx/d;

    .line 47
    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    iget-object v2, v0, Lx/d;->a:Landroid/content/ContentResolver;

    .line 51
    .line 52
    iget-object v3, v0, Lx/d;->b:Landroid/net/Uri;

    .line 53
    .line 54
    const/4 v4, 0x0

    .line 55
    invoke-virtual {v2, v3, v4, v0}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 56
    .line 57
    .line 58
    :cond_1
    sget v0, Lr/w;->a:I

    .line 59
    .line 60
    const/16 v2, 0x17

    .line 61
    .line 62
    iget-object v3, v1, Lx/e;->c:Landroid/os/Handler;

    .line 63
    .line 64
    iget-object v4, v1, Lx/e;->a:Landroid/content/Context;

    .line 65
    .line 66
    if-lt v0, v2, :cond_2

    .line 67
    .line 68
    iget-object v0, v1, Lx/e;->d:Lx/c;

    .line 69
    .line 70
    if-eqz v0, :cond_2

    .line 71
    .line 72
    const-string v2, "audio"

    .line 73
    .line 74
    invoke-virtual {v4, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    check-cast v2, Landroid/media/AudioManager;

    .line 79
    .line 80
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v2, v0, v3}, Landroid/media/AudioManager;->registerAudioDeviceCallback(Landroid/media/AudioDeviceCallback;Landroid/os/Handler;)V

    .line 84
    .line 85
    .line 86
    :cond_2
    new-instance v0, Landroid/content/IntentFilter;

    .line 87
    .line 88
    const-string v2, "android.media.action.HDMI_AUDIO_PLUG"

    .line 89
    .line 90
    invoke-direct {v0, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    const/4 v2, 0x0

    .line 94
    iget-object v5, v1, Lx/e;->e:Lr/m;

    .line 95
    .line 96
    invoke-virtual {v4, v5, v0, v2, v3}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Ljava/lang/String;Landroid/os/Handler;)Landroid/content/Intent;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iget-object v2, v1, Lx/e;->i:Lo/c;

    .line 101
    .line 102
    iget-object v3, v1, Lx/e;->h:Le1/b;

    .line 103
    .line 104
    invoke-static {v4, v0, v2, v3}, Lx/b;->b(Landroid/content/Context;Landroid/content/Intent;Lo/c;Le1/b;)Lx/b;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    iput-object v0, v1, Lx/e;->g:Lx/b;

    .line 109
    .line 110
    :goto_0
    iput-object v0, p0, Lx/v;->w:Lx/b;

    .line 111
    .line 112
    :cond_3
    return-void
.end method

.method public final r()V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lx/v;->V:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lx/v;->o()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Lx/v;->g:Lx/n;

    .line 11
    .line 12
    iget-wide v1, v0, Lx/n;->x:J

    .line 13
    .line 14
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    cmp-long v1, v1, v3

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    iget-object v1, v0, Lx/n;->I:Lr/q;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 29
    .line 30
    .line 31
    move-result-wide v1

    .line 32
    invoke-static {v1, v2}, Lr/w;->J(J)J

    .line 33
    .line 34
    .line 35
    move-result-wide v1

    .line 36
    iput-wide v1, v0, Lx/n;->x:J

    .line 37
    .line 38
    :cond_0
    iget-object v0, v0, Lx/n;->e:Lx/m;

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Lx/m;->a()V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lx/v;->v:Landroid/media/AudioTrack;

    .line 47
    .line 48
    invoke-virtual {v0}, Landroid/media/AudioTrack;->play()V

    .line 49
    .line 50
    .line 51
    :cond_1
    return-void
.end method

.method public final s()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lx/v;->T:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lx/v;->T:Z

    .line 7
    .line 8
    invoke-virtual {p0}, Lx/v;->k()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    iget-object v2, p0, Lx/v;->g:Lx/n;

    .line 13
    .line 14
    invoke-virtual {v2}, Lx/n;->b()J

    .line 15
    .line 16
    .line 17
    move-result-wide v3

    .line 18
    iput-wide v3, v2, Lx/n;->z:J

    .line 19
    .line 20
    iget-object v3, v2, Lx/n;->I:Lr/q;

    .line 21
    .line 22
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 26
    .line 27
    .line 28
    move-result-wide v3

    .line 29
    invoke-static {v3, v4}, Lr/w;->J(J)J

    .line 30
    .line 31
    .line 32
    move-result-wide v3

    .line 33
    iput-wide v3, v2, Lx/n;->x:J

    .line 34
    .line 35
    iput-wide v0, v2, Lx/n;->A:J

    .line 36
    .line 37
    iget-object v0, p0, Lx/v;->v:Landroid/media/AudioTrack;

    .line 38
    .line 39
    invoke-static {v0}, Lx/v;->p(Landroid/media/AudioTrack;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    const/4 v1, 0x0

    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    iput-boolean v1, p0, Lx/v;->U:Z

    .line 47
    .line 48
    :cond_0
    iget-object v0, p0, Lx/v;->v:Landroid/media/AudioTrack;

    .line 49
    .line 50
    invoke-virtual {v0}, Landroid/media/AudioTrack;->stop()V

    .line 51
    .line 52
    .line 53
    iput v1, p0, Lx/v;->F:I

    .line 54
    .line 55
    :cond_1
    return-void
.end method

.method public final t(J)V
    .locals 3

    .line 1
    invoke-virtual {p0, p1, p2}, Lx/v;->e(J)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lx/v;->R:Ljava/nio/ByteBuffer;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    goto/16 :goto_2

    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lx/v;->u:Lp/a;

    .line 11
    .line 12
    invoke-virtual {v0}, Lp/a;->d()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lx/v;->P:Ljava/nio/ByteBuffer;

    .line 19
    .line 20
    if-eqz v0, :cond_8

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Lx/v;->w(Ljava/nio/ByteBuffer;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p1, p2}, Lx/v;->e(J)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    :goto_0
    iget-object v0, p0, Lx/v;->u:Lp/a;

    .line 30
    .line 31
    invoke-virtual {v0}, Lp/a;->c()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_8

    .line 36
    .line 37
    :cond_2
    iget-object v0, p0, Lx/v;->u:Lp/a;

    .line 38
    .line 39
    invoke-virtual {v0}, Lp/a;->d()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_3

    .line 44
    .line 45
    sget-object v0, Lp/d;->a:Ljava/nio/ByteBuffer;

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_3
    iget-object v1, v0, Lp/a;->c:[Ljava/nio/ByteBuffer;

    .line 49
    .line 50
    invoke-virtual {v0}, Lp/a;->b()I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    aget-object v1, v1, v2

    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_4

    .line 61
    .line 62
    move-object v0, v1

    .line 63
    goto :goto_1

    .line 64
    :cond_4
    sget-object v1, Lp/d;->a:Ljava/nio/ByteBuffer;

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Lp/a;->e(Ljava/nio/ByteBuffer;)V

    .line 67
    .line 68
    .line 69
    iget-object v1, v0, Lp/a;->c:[Ljava/nio/ByteBuffer;

    .line 70
    .line 71
    invoke-virtual {v0}, Lp/a;->b()I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    aget-object v0, v1, v0

    .line 76
    .line 77
    :goto_1
    invoke-virtual {v0}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_5

    .line 82
    .line 83
    invoke-virtual {p0, v0}, Lx/v;->w(Ljava/nio/ByteBuffer;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, p1, p2}, Lx/v;->e(J)V

    .line 87
    .line 88
    .line 89
    iget-object v0, p0, Lx/v;->R:Ljava/nio/ByteBuffer;

    .line 90
    .line 91
    if-eqz v0, :cond_2

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_5
    iget-object v0, p0, Lx/v;->P:Ljava/nio/ByteBuffer;

    .line 95
    .line 96
    if-eqz v0, :cond_8

    .line 97
    .line 98
    invoke-virtual {v0}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-nez v0, :cond_6

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_6
    iget-object v0, p0, Lx/v;->u:Lp/a;

    .line 106
    .line 107
    iget-object v1, p0, Lx/v;->P:Ljava/nio/ByteBuffer;

    .line 108
    .line 109
    invoke-virtual {v0}, Lp/a;->d()Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-eqz v2, :cond_1

    .line 114
    .line 115
    iget-boolean v2, v0, Lp/a;->d:Z

    .line 116
    .line 117
    if-eqz v2, :cond_7

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_7
    invoke-virtual {v0, v1}, Lp/a;->e(Ljava/nio/ByteBuffer;)V

    .line 121
    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_8
    :goto_2
    return-void
.end method

.method public final u()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lx/v;->g()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lx/v;->e:LS0/Z;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, LS0/I;->l(I)LS0/G;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-virtual {v0}, LS0/G;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, LS0/G;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lp/d;

    .line 22
    .line 23
    invoke-interface {v2}, Lp/d;->reset()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v0, p0, Lx/v;->f:LS0/Z;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, LS0/I;->l(I)LS0/G;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :goto_1
    invoke-virtual {v0}, LS0/G;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_1

    .line 38
    .line 39
    invoke-virtual {v0}, LS0/G;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Lp/d;

    .line 44
    .line 45
    invoke-interface {v2}, Lp/d;->reset()V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    iget-object v0, p0, Lx/v;->u:Lp/a;

    .line 50
    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    iget-object v2, v0, Lp/a;->a:LS0/I;

    .line 54
    .line 55
    move v3, v1

    .line 56
    :goto_2
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->size()I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-ge v3, v4, :cond_2

    .line 61
    .line 62
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    check-cast v4, Lp/d;

    .line 67
    .line 68
    invoke-interface {v4}, Lp/d;->flush()V

    .line 69
    .line 70
    .line 71
    invoke-interface {v4}, Lp/d;->reset()V

    .line 72
    .line 73
    .line 74
    add-int/lit8 v3, v3, 0x1

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_2
    new-array v2, v1, [Ljava/nio/ByteBuffer;

    .line 78
    .line 79
    iput-object v2, v0, Lp/a;->c:[Ljava/nio/ByteBuffer;

    .line 80
    .line 81
    sget-object v2, Lp/b;->e:Lp/b;

    .line 82
    .line 83
    iput-boolean v1, v0, Lp/a;->d:Z

    .line 84
    .line 85
    :cond_3
    iput-boolean v1, p0, Lx/v;->V:Z

    .line 86
    .line 87
    iput-boolean v1, p0, Lx/v;->d0:Z

    .line 88
    .line 89
    return-void
.end method

.method public final v()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lx/v;->o()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    new-instance v0, Landroid/media/PlaybackParams;

    .line 8
    .line 9
    invoke-direct {v0}, Landroid/media/PlaybackParams;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/media/PlaybackParams;->allowDefaults()Landroid/media/PlaybackParams;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lx/v;->C:Lo/F;

    .line 17
    .line 18
    iget v1, v1, Lo/F;->a:F

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/media/PlaybackParams;->setSpeed(F)Landroid/media/PlaybackParams;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v1, p0, Lx/v;->C:Lo/F;

    .line 25
    .line 26
    iget v1, v1, Lo/F;->b:F

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/media/PlaybackParams;->setPitch(F)Landroid/media/PlaybackParams;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const/4 v1, 0x2

    .line 33
    invoke-virtual {v0, v1}, Landroid/media/PlaybackParams;->setAudioFallbackMode(I)Landroid/media/PlaybackParams;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    :try_start_0
    iget-object v1, p0, Lx/v;->v:Landroid/media/AudioTrack;

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Landroid/media/AudioTrack;->setPlaybackParams(Landroid/media/PlaybackParams;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catch_0
    move-exception v0

    .line 44
    const-string v1, "DefaultAudioSink"

    .line 45
    .line 46
    const-string v2, "Failed to set playback params"

    .line 47
    .line 48
    invoke-static {v1, v2, v0}, Lr/k;->x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    :goto_0
    new-instance v0, Lo/F;

    .line 52
    .line 53
    iget-object v1, p0, Lx/v;->v:Landroid/media/AudioTrack;

    .line 54
    .line 55
    invoke-virtual {v1}, Landroid/media/AudioTrack;->getPlaybackParams()Landroid/media/PlaybackParams;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v1}, Landroid/media/PlaybackParams;->getSpeed()F

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    iget-object v2, p0, Lx/v;->v:Landroid/media/AudioTrack;

    .line 64
    .line 65
    invoke-virtual {v2}, Landroid/media/AudioTrack;->getPlaybackParams()Landroid/media/PlaybackParams;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v2}, Landroid/media/PlaybackParams;->getPitch()F

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    invoke-direct {v0, v1, v2}, Lo/F;-><init>(FF)V

    .line 74
    .line 75
    .line 76
    iput-object v0, p0, Lx/v;->C:Lo/F;

    .line 77
    .line 78
    iget v0, v0, Lo/F;->a:F

    .line 79
    .line 80
    iget-object v1, p0, Lx/v;->g:Lx/n;

    .line 81
    .line 82
    iput v0, v1, Lx/n;->i:F

    .line 83
    .line 84
    iget-object v0, v1, Lx/n;->e:Lx/m;

    .line 85
    .line 86
    if-eqz v0, :cond_0

    .line 87
    .line 88
    invoke-virtual {v0}, Lx/m;->a()V

    .line 89
    .line 90
    .line 91
    :cond_0
    invoke-virtual {v1}, Lx/n;->d()V

    .line 92
    .line 93
    .line 94
    :cond_1
    return-void
.end method

.method public final w(Ljava/nio/ByteBuffer;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lx/v;->R:Ljava/nio/ByteBuffer;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    :goto_0
    invoke-static {v1}, Lr/k;->g(Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual/range {p1 .. p1}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    iget-object v1, v0, Lx/v;->t:Lx/p;

    .line 21
    .line 22
    iget v1, v1, Lx/p;->c:I

    .line 23
    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    const-wide/16 v1, 0x14

    .line 28
    .line 29
    invoke-static {v1, v2}, Lr/w;->J(J)J

    .line 30
    .line 31
    .line 32
    move-result-wide v3

    .line 33
    iget-object v1, v0, Lx/v;->t:Lx/p;

    .line 34
    .line 35
    iget v1, v1, Lx/p;->e:I

    .line 36
    .line 37
    int-to-long v5, v1

    .line 38
    const-wide/32 v7, 0xf4240

    .line 39
    .line 40
    .line 41
    sget-object v9, Ljava/math/RoundingMode;->UP:Ljava/math/RoundingMode;

    .line 42
    .line 43
    invoke-static/range {v3 .. v9}, Lr/w;->R(JJJLjava/math/RoundingMode;)J

    .line 44
    .line 45
    .line 46
    move-result-wide v1

    .line 47
    long-to-int v1, v1

    .line 48
    invoke-virtual {v0}, Lx/v;->k()J

    .line 49
    .line 50
    .line 51
    move-result-wide v2

    .line 52
    int-to-long v4, v1

    .line 53
    cmp-long v6, v2, v4

    .line 54
    .line 55
    if-ltz v6, :cond_3

    .line 56
    .line 57
    :goto_1
    move-object/from16 v3, p1

    .line 58
    .line 59
    goto/16 :goto_8

    .line 60
    .line 61
    :cond_3
    iget-object v6, v0, Lx/v;->t:Lx/p;

    .line 62
    .line 63
    iget v7, v6, Lx/p;->g:I

    .line 64
    .line 65
    iget v6, v6, Lx/p;->d:I

    .line 66
    .line 67
    long-to-int v2, v2

    .line 68
    invoke-virtual/range {p1 .. p1}, Ljava/nio/Buffer;->remaining()I

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    invoke-static {v3}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 77
    .line 78
    .line 79
    move-result-object v8

    .line 80
    invoke-virtual {v3, v8}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-virtual/range {p1 .. p1}, Ljava/nio/Buffer;->position()I

    .line 85
    .line 86
    .line 87
    move-result v8

    .line 88
    :cond_4
    :goto_2
    invoke-virtual/range {p1 .. p1}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 89
    .line 90
    .line 91
    move-result v9

    .line 92
    if-eqz v9, :cond_17

    .line 93
    .line 94
    if-ge v2, v1, :cond_17

    .line 95
    .line 96
    const/high16 v12, 0x50000000

    .line 97
    .line 98
    const/high16 v13, 0x10000000

    .line 99
    .line 100
    const/16 v14, 0x16

    .line 101
    .line 102
    const/16 v15, 0x15

    .line 103
    .line 104
    const/high16 v16, 0x4f000000

    .line 105
    .line 106
    const/4 v9, 0x4

    .line 107
    const/high16 v17, -0x31000000

    .line 108
    .line 109
    const/4 v10, 0x3

    .line 110
    const/4 v11, 0x2

    .line 111
    if-eq v7, v11, :cond_d

    .line 112
    .line 113
    if-eq v7, v10, :cond_c

    .line 114
    .line 115
    if-eq v7, v9, :cond_a

    .line 116
    .line 117
    if-eq v7, v15, :cond_9

    .line 118
    .line 119
    if-eq v7, v14, :cond_8

    .line 120
    .line 121
    if-eq v7, v13, :cond_7

    .line 122
    .line 123
    if-eq v7, v12, :cond_6

    .line 124
    .line 125
    const/high16 v12, 0x60000000

    .line 126
    .line 127
    if-ne v7, v12, :cond_5

    .line 128
    .line 129
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 130
    .line 131
    .line 132
    move-result v12

    .line 133
    and-int/lit16 v12, v12, 0xff

    .line 134
    .line 135
    shl-int/lit8 v12, v12, 0x18

    .line 136
    .line 137
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 138
    .line 139
    .line 140
    move-result v13

    .line 141
    and-int/lit16 v13, v13, 0xff

    .line 142
    .line 143
    shl-int/lit8 v13, v13, 0x10

    .line 144
    .line 145
    or-int/2addr v12, v13

    .line 146
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 147
    .line 148
    .line 149
    move-result v13

    .line 150
    and-int/lit16 v13, v13, 0xff

    .line 151
    .line 152
    shl-int/lit8 v13, v13, 0x8

    .line 153
    .line 154
    or-int/2addr v12, v13

    .line 155
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 156
    .line 157
    .line 158
    move-result v13

    .line 159
    and-int/lit16 v13, v13, 0xff

    .line 160
    .line 161
    :goto_3
    or-int/2addr v12, v13

    .line 162
    goto/16 :goto_6

    .line 163
    .line 164
    :cond_5
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 165
    .line 166
    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 167
    .line 168
    .line 169
    throw v1

    .line 170
    :cond_6
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 171
    .line 172
    .line 173
    move-result v12

    .line 174
    and-int/lit16 v12, v12, 0xff

    .line 175
    .line 176
    shl-int/lit8 v12, v12, 0x18

    .line 177
    .line 178
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 179
    .line 180
    .line 181
    move-result v13

    .line 182
    and-int/lit16 v13, v13, 0xff

    .line 183
    .line 184
    shl-int/lit8 v13, v13, 0x10

    .line 185
    .line 186
    or-int/2addr v12, v13

    .line 187
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 188
    .line 189
    .line 190
    move-result v13

    .line 191
    and-int/lit16 v13, v13, 0xff

    .line 192
    .line 193
    shl-int/lit8 v13, v13, 0x8

    .line 194
    .line 195
    goto :goto_3

    .line 196
    :cond_7
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 197
    .line 198
    .line 199
    move-result v12

    .line 200
    and-int/lit16 v12, v12, 0xff

    .line 201
    .line 202
    shl-int/lit8 v12, v12, 0x18

    .line 203
    .line 204
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 205
    .line 206
    .line 207
    move-result v13

    .line 208
    and-int/lit16 v13, v13, 0xff

    .line 209
    .line 210
    shl-int/lit8 v13, v13, 0x10

    .line 211
    .line 212
    goto :goto_3

    .line 213
    :cond_8
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 214
    .line 215
    .line 216
    move-result v12

    .line 217
    and-int/lit16 v12, v12, 0xff

    .line 218
    .line 219
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 220
    .line 221
    .line 222
    move-result v13

    .line 223
    and-int/lit16 v13, v13, 0xff

    .line 224
    .line 225
    shl-int/lit8 v13, v13, 0x8

    .line 226
    .line 227
    or-int/2addr v12, v13

    .line 228
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 229
    .line 230
    .line 231
    move-result v13

    .line 232
    and-int/lit16 v13, v13, 0xff

    .line 233
    .line 234
    shl-int/lit8 v13, v13, 0x10

    .line 235
    .line 236
    or-int/2addr v12, v13

    .line 237
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 238
    .line 239
    .line 240
    move-result v13

    .line 241
    :goto_4
    and-int/lit16 v13, v13, 0xff

    .line 242
    .line 243
    shl-int/lit8 v13, v13, 0x18

    .line 244
    .line 245
    goto :goto_3

    .line 246
    :cond_9
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 247
    .line 248
    .line 249
    move-result v12

    .line 250
    and-int/lit16 v12, v12, 0xff

    .line 251
    .line 252
    shl-int/lit8 v12, v12, 0x8

    .line 253
    .line 254
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 255
    .line 256
    .line 257
    move-result v13

    .line 258
    and-int/lit16 v13, v13, 0xff

    .line 259
    .line 260
    shl-int/lit8 v13, v13, 0x10

    .line 261
    .line 262
    or-int/2addr v12, v13

    .line 263
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 264
    .line 265
    .line 266
    move-result v13

    .line 267
    goto :goto_4

    .line 268
    :cond_a
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 269
    .line 270
    .line 271
    move-result v12

    .line 272
    const/high16 v13, -0x40800000    # -1.0f

    .line 273
    .line 274
    const/high16 v14, 0x3f800000    # 1.0f

    .line 275
    .line 276
    invoke-static {v12, v13, v14}, Lr/w;->h(FFF)F

    .line 277
    .line 278
    .line 279
    move-result v12

    .line 280
    const/4 v13, 0x0

    .line 281
    cmpg-float v13, v12, v13

    .line 282
    .line 283
    if-gez v13, :cond_b

    .line 284
    .line 285
    neg-float v12, v12

    .line 286
    mul-float v12, v12, v17

    .line 287
    .line 288
    :goto_5
    float-to-int v12, v12

    .line 289
    goto :goto_6

    .line 290
    :cond_b
    mul-float v12, v12, v16

    .line 291
    .line 292
    goto :goto_5

    .line 293
    :cond_c
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 294
    .line 295
    .line 296
    move-result v12

    .line 297
    and-int/lit16 v12, v12, 0xff

    .line 298
    .line 299
    shl-int/lit8 v12, v12, 0x18

    .line 300
    .line 301
    goto :goto_6

    .line 302
    :cond_d
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 303
    .line 304
    .line 305
    move-result v12

    .line 306
    and-int/lit16 v12, v12, 0xff

    .line 307
    .line 308
    shl-int/lit8 v12, v12, 0x10

    .line 309
    .line 310
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 311
    .line 312
    .line 313
    move-result v13

    .line 314
    goto :goto_4

    .line 315
    :goto_6
    int-to-long v12, v12

    .line 316
    int-to-long v9, v2

    .line 317
    mul-long/2addr v12, v9

    .line 318
    div-long/2addr v12, v4

    .line 319
    long-to-int v9, v12

    .line 320
    if-eq v7, v11, :cond_16

    .line 321
    .line 322
    const/4 v10, 0x3

    .line 323
    if-eq v7, v10, :cond_15

    .line 324
    .line 325
    const/4 v14, 0x4

    .line 326
    if-eq v7, v14, :cond_13

    .line 327
    .line 328
    if-eq v7, v15, :cond_12

    .line 329
    .line 330
    const/16 v10, 0x16

    .line 331
    .line 332
    if-eq v7, v10, :cond_11

    .line 333
    .line 334
    const/high16 v10, 0x10000000

    .line 335
    .line 336
    if-eq v7, v10, :cond_10

    .line 337
    .line 338
    const/high16 v10, 0x50000000

    .line 339
    .line 340
    if-eq v7, v10, :cond_f

    .line 341
    .line 342
    const/high16 v12, 0x60000000

    .line 343
    .line 344
    if-ne v7, v12, :cond_e

    .line 345
    .line 346
    shr-int/lit8 v10, v9, 0x18

    .line 347
    .line 348
    int-to-byte v10, v10

    .line 349
    invoke-virtual {v3, v10}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 350
    .line 351
    .line 352
    shr-int/lit8 v10, v9, 0x10

    .line 353
    .line 354
    int-to-byte v10, v10

    .line 355
    invoke-virtual {v3, v10}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 356
    .line 357
    .line 358
    shr-int/lit8 v10, v9, 0x8

    .line 359
    .line 360
    int-to-byte v10, v10

    .line 361
    invoke-virtual {v3, v10}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 362
    .line 363
    .line 364
    int-to-byte v9, v9

    .line 365
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 366
    .line 367
    .line 368
    goto/16 :goto_7

    .line 369
    .line 370
    :cond_e
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 371
    .line 372
    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 373
    .line 374
    .line 375
    throw v1

    .line 376
    :cond_f
    shr-int/lit8 v10, v9, 0x18

    .line 377
    .line 378
    int-to-byte v10, v10

    .line 379
    invoke-virtual {v3, v10}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 380
    .line 381
    .line 382
    shr-int/lit8 v10, v9, 0x10

    .line 383
    .line 384
    int-to-byte v10, v10

    .line 385
    invoke-virtual {v3, v10}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 386
    .line 387
    .line 388
    shr-int/lit8 v9, v9, 0x8

    .line 389
    .line 390
    int-to-byte v9, v9

    .line 391
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 392
    .line 393
    .line 394
    goto :goto_7

    .line 395
    :cond_10
    shr-int/lit8 v10, v9, 0x18

    .line 396
    .line 397
    int-to-byte v10, v10

    .line 398
    invoke-virtual {v3, v10}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 399
    .line 400
    .line 401
    shr-int/lit8 v9, v9, 0x10

    .line 402
    .line 403
    int-to-byte v9, v9

    .line 404
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 405
    .line 406
    .line 407
    goto :goto_7

    .line 408
    :cond_11
    int-to-byte v10, v9

    .line 409
    invoke-virtual {v3, v10}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 410
    .line 411
    .line 412
    shr-int/lit8 v10, v9, 0x8

    .line 413
    .line 414
    int-to-byte v10, v10

    .line 415
    invoke-virtual {v3, v10}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 416
    .line 417
    .line 418
    shr-int/lit8 v10, v9, 0x10

    .line 419
    .line 420
    int-to-byte v10, v10

    .line 421
    invoke-virtual {v3, v10}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 422
    .line 423
    .line 424
    shr-int/lit8 v9, v9, 0x18

    .line 425
    .line 426
    int-to-byte v9, v9

    .line 427
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 428
    .line 429
    .line 430
    goto :goto_7

    .line 431
    :cond_12
    shr-int/lit8 v10, v9, 0x8

    .line 432
    .line 433
    int-to-byte v10, v10

    .line 434
    invoke-virtual {v3, v10}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 435
    .line 436
    .line 437
    shr-int/lit8 v10, v9, 0x10

    .line 438
    .line 439
    int-to-byte v10, v10

    .line 440
    invoke-virtual {v3, v10}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 441
    .line 442
    .line 443
    shr-int/lit8 v9, v9, 0x18

    .line 444
    .line 445
    int-to-byte v9, v9

    .line 446
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 447
    .line 448
    .line 449
    goto :goto_7

    .line 450
    :cond_13
    if-gez v9, :cond_14

    .line 451
    .line 452
    int-to-float v9, v9

    .line 453
    neg-float v9, v9

    .line 454
    div-float v9, v9, v17

    .line 455
    .line 456
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->putFloat(F)Ljava/nio/ByteBuffer;

    .line 457
    .line 458
    .line 459
    goto :goto_7

    .line 460
    :cond_14
    int-to-float v9, v9

    .line 461
    div-float v9, v9, v16

    .line 462
    .line 463
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->putFloat(F)Ljava/nio/ByteBuffer;

    .line 464
    .line 465
    .line 466
    goto :goto_7

    .line 467
    :cond_15
    shr-int/lit8 v9, v9, 0x18

    .line 468
    .line 469
    int-to-byte v9, v9

    .line 470
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 471
    .line 472
    .line 473
    goto :goto_7

    .line 474
    :cond_16
    shr-int/lit8 v10, v9, 0x10

    .line 475
    .line 476
    int-to-byte v10, v10

    .line 477
    invoke-virtual {v3, v10}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 478
    .line 479
    .line 480
    shr-int/lit8 v9, v9, 0x18

    .line 481
    .line 482
    int-to-byte v9, v9

    .line 483
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 484
    .line 485
    .line 486
    :goto_7
    invoke-virtual/range {p1 .. p1}, Ljava/nio/Buffer;->position()I

    .line 487
    .line 488
    .line 489
    move-result v9

    .line 490
    add-int v10, v8, v6

    .line 491
    .line 492
    if-ne v9, v10, :cond_4

    .line 493
    .line 494
    add-int/lit8 v2, v2, 0x1

    .line 495
    .line 496
    invoke-virtual/range {p1 .. p1}, Ljava/nio/Buffer;->position()I

    .line 497
    .line 498
    .line 499
    move-result v8

    .line 500
    goto/16 :goto_2

    .line 501
    .line 502
    :cond_17
    move-object/from16 v1, p1

    .line 503
    .line 504
    invoke-virtual {v3, v1}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 505
    .line 506
    .line 507
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 508
    .line 509
    .line 510
    :goto_8
    iput-object v3, v0, Lx/v;->R:Ljava/nio/ByteBuffer;

    .line 511
    .line 512
    return-void
.end method

.method public final x()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lx/v;->t:Lx/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, v0, Lx/p;->j:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget v0, Lr/w;->a:I

    .line 10
    .line 11
    const/16 v1, 0x17

    .line 12
    .line 13
    if-lt v0, v1, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method
