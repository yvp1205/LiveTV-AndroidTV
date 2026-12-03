.class public final Ls1/a;
.super Lq1/a;
.source "SourceFile"


# instance fields
.field public e:Z


# virtual methods
.method public final g()V
    .locals 8

    .line 1
    iget-object v0, p0, Lq1/a;->c:Lv/p;

    .line 2
    .line 3
    check-cast v0, Lv/D;

    .line 4
    .line 5
    invoke-virtual {v0}, Lv/D;->D()V

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Lv/D;->Z:Lo/Y;

    .line 9
    .line 10
    iget v3, v1, Lo/Y;->a:I

    .line 11
    .line 12
    iget v4, v1, Lo/Y;->b:I

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    if-eqz v3, :cond_1

    .line 16
    .line 17
    if-eqz v4, :cond_1

    .line 18
    .line 19
    iget-boolean v2, p0, Ls1/a;->e:Z

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {v0}, Lv/D;->D()V

    .line 25
    .line 26
    .line 27
    iget-object v2, v0, Lv/D;->L:Lo/n;

    .line 28
    .line 29
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    iget v2, v2, Lo/n;->x:I

    .line 33
    .line 34
    :try_start_0
    invoke-static {v2}, LB/z;->a(I)I

    .line 35
    .line 36
    .line 37
    move-result v1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    :catch_0
    :cond_1
    :goto_0
    invoke-virtual {v0}, Lv/D;->n()J

    .line 39
    .line 40
    .line 41
    move-result-wide v5

    .line 42
    invoke-static {v1}, LB/z;->e(I)I

    .line 43
    .line 44
    .line 45
    move-result v7

    .line 46
    iget-object v2, p0, Lq1/a;->d:Lq1/p;

    .line 47
    .line 48
    invoke-virtual/range {v2 .. v7}, Lq1/p;->a(IIJI)V

    .line 49
    .line 50
    .line 51
    return-void
.end method
