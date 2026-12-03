.class public abstract Lq1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo/H;


# instance fields
.field public a:Z

.field public b:Z

.field public final c:Lv/p;

.field public final d:Lq1/p;


# direct methods
.method public constructor <init>(Lv/p;Lq1/p;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lq1/a;->a:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lq1/a;->b:Z

    .line 8
    .line 9
    iput-object p1, p0, Lq1/a;->c:Lv/p;

    .line 10
    .line 11
    iput-object p2, p0, Lq1/a;->d:Lq1/p;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final D(Z)V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "event"

    .line 7
    .line 8
    const-string v2, "isPlayingStateUpdate"

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    const-string v1, "isPlaying"

    .line 14
    .line 15
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lq1/a;->d:Lq1/p;

    .line 23
    .line 24
    iget-object p1, p1, Lq1/p;->a:Lq1/n;

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Lq1/n;->c(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public abstract g()V
.end method

.method public final r(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lq1/a;->d:Lq1/p;

    .line 2
    .line 3
    iget-object v0, v0, Lq1/p;->a:Lq1/n;

    .line 4
    .line 5
    iget-boolean v1, p0, Lq1/a;->a:Z

    .line 6
    .line 7
    if-ne v1, p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iput-boolean p1, p0, Lq1/a;->a:Z

    .line 11
    .line 12
    const-string v1, "event"

    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    new-instance p1, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v2, "bufferingStart"

    .line 22
    .line 23
    invoke-virtual {p1, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lq1/n;->c(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    new-instance p1, Ljava/util/HashMap;

    .line 31
    .line 32
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string v2, "bufferingEnd"

    .line 36
    .line 37
    invoke-virtual {p1, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, p1}, Lq1/n;->c(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final t(I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lq1/a;->d:Lq1/p;

    .line 2
    .line 3
    iget-object v0, v0, Lq1/p;->a:Lq1/n;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const-string v2, "event"

    .line 7
    .line 8
    const/4 v3, 0x2

    .line 9
    if-eq p1, v3, :cond_2

    .line 10
    .line 11
    const/4 v4, 0x3

    .line 12
    if-eq p1, v4, :cond_1

    .line 13
    .line 14
    const/4 v1, 0x4

    .line 15
    if-eq p1, v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v1, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v4, "completed"

    .line 24
    .line 25
    invoke-virtual {v1, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lq1/n;->c(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iget-boolean v0, p0, Lq1/a;->b:Z

    .line 33
    .line 34
    if-nez v0, :cond_3

    .line 35
    .line 36
    iput-boolean v1, p0, Lq1/a;->b:Z

    .line 37
    .line 38
    invoke-virtual {p0}, Lq1/a;->g()V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-virtual {p0, v1}, Lq1/a;->r(Z)V

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, Lq1/a;->c:Lv/p;

    .line 46
    .line 47
    check-cast v1, Lv/D;

    .line 48
    .line 49
    invoke-virtual {v1}, Lv/D;->e()J

    .line 50
    .line 51
    .line 52
    move-result-wide v4

    .line 53
    new-instance v1, Ljava/util/HashMap;

    .line 54
    .line 55
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 56
    .line 57
    .line 58
    const-string v6, "bufferingUpdate"

    .line 59
    .line 60
    invoke-virtual {v1, v2, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    const-string v2, "position"

    .line 64
    .line 65
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    invoke-virtual {v1, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, v1}, Lq1/n;->c(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :cond_3
    :goto_0
    if-eq p1, v3, :cond_4

    .line 76
    .line 77
    const/4 p1, 0x0

    .line 78
    invoke-virtual {p0, p1}, Lq1/a;->r(Z)V

    .line 79
    .line 80
    .line 81
    :cond_4
    return-void
.end method

.method public final y(Lo/E;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lq1/a;->r(Z)V

    .line 3
    .line 4
    .line 5
    iget v0, p1, Lo/E;->j:I

    .line 6
    .line 7
    const/16 v1, 0x3ea

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lq1/a;->c:Lv/p;

    .line 12
    .line 13
    move-object v0, p1

    .line 14
    check-cast v0, LZ/d;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    move-object v1, v0

    .line 20
    check-cast v1, Lv/D;

    .line 21
    .line 22
    invoke-virtual {v1}, Lv/D;->i()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v2, v3, v1}, LZ/d;->c(JI)V

    .line 32
    .line 33
    .line 34
    check-cast p1, Lv/D;

    .line 35
    .line 36
    invoke-virtual {p1}, Lv/D;->u()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    const-string v1, "Video player had error "

    .line 43
    .line 44
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iget-object v0, p0, Lq1/a;->d:Lq1/p;

    .line 55
    .line 56
    iget-object v0, v0, Lq1/p;->a:Lq1/n;

    .line 57
    .line 58
    invoke-virtual {v0, p1}, Lq1/n;->a(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method
