.class public final LL/T;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq0/l;


# instance fields
.field public j:Ljava/lang/Object;

.field public k:Ljava/lang/Object;

.field public l:Ljava/lang/Object;

.field public m:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 2

    packed-switch p1, :pswitch_data_0

    .line 1
    new-instance p1, LB/k;

    const/16 v0, 0x11

    .line 2
    invoke-direct {p1, v0}, LB/k;-><init>(I)V

    .line 3
    new-instance v0, LB/k;

    const/16 v1, 0x10

    .line 4
    invoke-direct {v0, v1}, LB/k;-><init>(I)V

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    iput-object v1, p0, LL/T;->j:Ljava/lang/Object;

    .line 7
    iput-object p1, p0, LL/T;->k:Ljava/lang/Object;

    .line 8
    iput-object v0, p0, LL/T;->l:Ljava/lang/Object;

    return-void

    .line 9
    :pswitch_0
    new-instance p1, Ljava/util/Random;

    invoke-direct {p1}, Ljava/util/Random;-><init>()V

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LL/T;->l:Ljava/lang/Object;

    .line 12
    iput-object p1, p0, LL/T;->m:Ljava/lang/Object;

    .line 13
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LL/T;->j:Ljava/lang/Object;

    .line 14
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LL/T;->k:Ljava/lang/Object;

    return-void

    .line 15
    :pswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    new-instance p1, Lr/o;

    invoke-direct {p1}, Lr/o;-><init>()V

    iput-object p1, p0, LL/T;->j:Ljava/lang/Object;

    .line 17
    new-instance p1, Lr/o;

    invoke-direct {p1}, Lr/o;-><init>()V

    iput-object p1, p0, LL/T;->k:Ljava/lang/Object;

    .line 18
    new-instance p1, Lt0/a;

    invoke-direct {p1}, Lt0/a;-><init>()V

    iput-object p1, p0, LL/T;->l:Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public constructor <init>(LS0/Z;Ls/i;Ls/i;Ls/i;)V
    .locals 0

    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_0

    .line 20
    invoke-static {p1}, LS0/I;->j(Ljava/util/Collection;)LS0/I;

    move-result-object p1

    goto :goto_0

    :cond_0
    sget-object p1, LS0/I;->k:LS0/G;

    .line 21
    sget-object p1, LS0/Z;->n:LS0/Z;

    .line 22
    :goto_0
    iput-object p1, p0, LL/T;->j:Ljava/lang/Object;

    .line 23
    iput-object p2, p0, LL/T;->k:Ljava/lang/Object;

    .line 24
    iput-object p3, p0, LL/T;->l:Ljava/lang/Object;

    .line 25
    iput-object p4, p0, LL/T;->m:Ljava/lang/Object;

    return-void
.end method

.method public static g(JLjava/util/HashMap;)V
    .locals 5

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Ljava/util/Map$Entry;

    .line 25
    .line 26
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    check-cast v3, Ljava/lang/Long;

    .line 31
    .line 32
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 33
    .line 34
    .line 35
    move-result-wide v3

    .line 36
    cmp-long v3, v3, p0

    .line 37
    .line 38
    if-gtz v3, :cond_0

    .line 39
    .line 40
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const/4 p0, 0x0

    .line 49
    :goto_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-ge p0, p1, :cond_2

    .line 54
    .line 55
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    add-int/lit8 p0, p0, 0x1

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    return-void
.end method


# virtual methods
.method public a(Ljava/util/List;)Ljava/util/ArrayList;
    .locals 6

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-object v2, p0, LL/T;->j:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-static {v0, v1, v2}, LL/T;->g(JLjava/util/HashMap;)V

    .line 10
    .line 11
    .line 12
    iget-object v3, p0, LL/T;->k:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v3, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-static {v0, v1, v3}, LL/T;->g(JLjava/util/HashMap;)V

    .line 17
    .line 18
    .line 19
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-ge v1, v4, :cond_1

    .line 30
    .line 31
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Lz/b;

    .line 36
    .line 37
    iget-object v5, v4, Lz/b;->b:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v2, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    if-nez v5, :cond_0

    .line 44
    .line 45
    iget v5, v4, Lz/b;->c:I

    .line 46
    .line 47
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-virtual {v3, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    if-nez v5, :cond_0

    .line 56
    .line 57
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    return-object v0
.end method

.method public b()Landroid/text/SpannableString;
    .locals 6

    .line 1
    iget-object v0, p0, LL/T;->j:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    return-object v0

    .line 9
    :cond_0
    new-instance v0, Landroid/text/SpannableString;

    .line 10
    .line 11
    iget-object v1, p0, LL/T;->j:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v1, Ljava/lang/String;

    .line 14
    .line 15
    invoke-direct {v0, v1}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, LL/T;->k:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v1, Ljava/util/List;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    if-eqz v1, :cond_3

    .line 24
    .line 25
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_3

    .line 34
    .line 35
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    check-cast v3, Lio/flutter/view/q;

    .line 40
    .line 41
    iget v4, v3, Lio/flutter/view/q;->c:I

    .line 42
    .line 43
    invoke-static {v4}, LC0/c;->a(I)I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-eqz v4, :cond_2

    .line 48
    .line 49
    const/4 v5, 0x1

    .line 50
    if-eq v4, v5, :cond_1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    move-object v4, v3

    .line 54
    check-cast v4, Lio/flutter/view/o;

    .line 55
    .line 56
    iget-object v4, v4, Lio/flutter/view/o;->d:Ljava/lang/String;

    .line 57
    .line 58
    invoke-static {v4}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    new-instance v5, Landroid/text/style/LocaleSpan;

    .line 63
    .line 64
    invoke-direct {v5, v4}, Landroid/text/style/LocaleSpan;-><init>(Ljava/util/Locale;)V

    .line 65
    .line 66
    .line 67
    iget v4, v3, Lio/flutter/view/q;->a:I

    .line 68
    .line 69
    iget v3, v3, Lio/flutter/view/q;->b:I

    .line 70
    .line 71
    invoke-virtual {v0, v5, v4, v3, v2}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    new-instance v4, Landroid/text/style/TtsSpan$Builder;

    .line 76
    .line 77
    const-string v5, "android.type.verbatim"

    .line 78
    .line 79
    invoke-direct {v4, v5}, Landroid/text/style/TtsSpan$Builder;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v4}, Landroid/text/style/TtsSpan$Builder;->build()Landroid/text/style/TtsSpan;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    iget v5, v3, Lio/flutter/view/q;->a:I

    .line 87
    .line 88
    iget v3, v3, Lio/flutter/view/q;->b:I

    .line 89
    .line 90
    invoke-virtual {v0, v4, v5, v3, v2}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_3
    iget-object v1, p0, LL/T;->m:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v1, Ljava/lang/String;

    .line 97
    .line 98
    if-eqz v1, :cond_4

    .line 99
    .line 100
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-nez v1, :cond_4

    .line 105
    .line 106
    new-instance v1, Landroid/text/style/URLSpan;

    .line 107
    .line 108
    iget-object v3, p0, LL/T;->m:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v3, Ljava/lang/String;

    .line 111
    .line 112
    invoke-direct {v1, v3}, Landroid/text/style/URLSpan;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    iget-object v3, p0, LL/T;->j:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v3, Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    invoke-virtual {v0, v1, v2, v3, v2}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 124
    .line 125
    .line 126
    :cond_4
    iget-object v1, p0, LL/T;->l:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast v1, Ljava/lang/String;

    .line 129
    .line 130
    if-eqz v1, :cond_5

    .line 131
    .line 132
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-nez v1, :cond_5

    .line 137
    .line 138
    iget-object v1, p0, LL/T;->l:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast v1, Ljava/lang/String;

    .line 141
    .line 142
    invoke-static {v1}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    new-instance v3, Landroid/text/style/LocaleSpan;

    .line 147
    .line 148
    invoke-direct {v3, v1}, Landroid/text/style/LocaleSpan;-><init>(Ljava/util/Locale;)V

    .line 149
    .line 150
    .line 151
    iget-object v1, p0, LL/T;->j:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast v1, Ljava/lang/String;

    .line 154
    .line 155
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    invoke-virtual {v0, v3, v2, v1, v2}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 160
    .line 161
    .line 162
    :cond_5
    return-object v0
.end method

.method public c(Landroid/content/Context;)Ljava/io/File;
    .locals 4

    .line 1
    iget-object v0, p0, LL/T;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LB/k;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const-string v0, "flutter"

    .line 9
    .line 10
    invoke-static {v0}, Ljava/lang/System;->mapLibraryName(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Ljava/io/File;

    .line 15
    .line 16
    const-string v2, "lib"

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-virtual {p1, v2, v3}, Landroid/content/Context;->getDir(Ljava/lang/String;I)Ljava/io/File;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-direct {v1, p1, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-object v1
.end method

.method public varargs e(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 1

    .line 1
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p2, p0, LL/T;->m:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p2, LA0/a;

    .line 10
    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lio/flutter/embedding/engine/FlutterJNI;->a(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public f([BIILq0/k;Lr/c;)V
    .locals 38

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p2

    .line 4
    .line 5
    iget-object v2, v1, LL/T;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Lt0/a;

    .line 8
    .line 9
    iget-object v3, v1, LL/T;->j:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v3, Lr/o;

    .line 12
    .line 13
    add-int v4, v0, p3

    .line 14
    .line 15
    move-object/from16 v5, p1

    .line 16
    .line 17
    invoke-virtual {v3, v5, v4}, Lr/o;->E([BI)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v3, v0}, Lr/o;->G(I)V

    .line 21
    .line 22
    .line 23
    iget-object v0, v1, LL/T;->k:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, Lr/o;

    .line 26
    .line 27
    invoke-virtual {v3}, Lr/o;->a()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    const/4 v5, 0x0

    .line 32
    const/4 v6, 0x2

    .line 33
    if-lez v4, :cond_8

    .line 34
    .line 35
    invoke-virtual {v3}, Lr/o;->e()I

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    const/16 v7, 0x78

    .line 40
    .line 41
    if-ne v4, v7, :cond_8

    .line 42
    .line 43
    iget-object v4, v1, LL/T;->m:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v4, Ljava/util/zip/Inflater;

    .line 46
    .line 47
    if-nez v4, :cond_0

    .line 48
    .line 49
    new-instance v4, Ljava/util/zip/Inflater;

    .line 50
    .line 51
    invoke-direct {v4}, Ljava/util/zip/Inflater;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object v4, v1, LL/T;->m:Ljava/lang/Object;

    .line 55
    .line 56
    :cond_0
    iget-object v4, v1, LL/T;->m:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v4, Ljava/util/zip/Inflater;

    .line 59
    .line 60
    sget v7, Lr/w;->a:I

    .line 61
    .line 62
    invoke-virtual {v3}, Lr/o;->a()I

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    if-gtz v7, :cond_1

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_1
    iget-object v7, v0, Lr/o;->a:[B

    .line 70
    .line 71
    array-length v7, v7

    .line 72
    invoke-virtual {v3}, Lr/o;->a()I

    .line 73
    .line 74
    .line 75
    move-result v8

    .line 76
    if-ge v7, v8, :cond_2

    .line 77
    .line 78
    invoke-virtual {v3}, Lr/o;->a()I

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    mul-int/2addr v7, v6

    .line 83
    invoke-virtual {v0, v7}, Lr/o;->b(I)V

    .line 84
    .line 85
    .line 86
    :cond_2
    if-nez v4, :cond_3

    .line 87
    .line 88
    new-instance v4, Ljava/util/zip/Inflater;

    .line 89
    .line 90
    invoke-direct {v4}, Ljava/util/zip/Inflater;-><init>()V

    .line 91
    .line 92
    .line 93
    :cond_3
    iget-object v7, v3, Lr/o;->a:[B

    .line 94
    .line 95
    iget v8, v3, Lr/o;->b:I

    .line 96
    .line 97
    invoke-virtual {v3}, Lr/o;->a()I

    .line 98
    .line 99
    .line 100
    move-result v9

    .line 101
    invoke-virtual {v4, v7, v8, v9}, Ljava/util/zip/Inflater;->setInput([BII)V

    .line 102
    .line 103
    .line 104
    move v7, v5

    .line 105
    :cond_4
    :goto_0
    :try_start_0
    iget-object v8, v0, Lr/o;->a:[B

    .line 106
    .line 107
    array-length v9, v8

    .line 108
    sub-int/2addr v9, v7

    .line 109
    invoke-virtual {v4, v8, v7, v9}, Ljava/util/zip/Inflater;->inflate([BII)I

    .line 110
    .line 111
    .line 112
    move-result v8

    .line 113
    add-int/2addr v7, v8

    .line 114
    invoke-virtual {v4}, Ljava/util/zip/Inflater;->finished()Z

    .line 115
    .line 116
    .line 117
    move-result v8

    .line 118
    if-eqz v8, :cond_5

    .line 119
    .line 120
    invoke-virtual {v0, v7}, Lr/o;->F(I)V
    :try_end_0
    .catch Ljava/util/zip/DataFormatException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 121
    .line 122
    .line 123
    invoke-virtual {v4}, Ljava/util/zip/Inflater;->reset()V

    .line 124
    .line 125
    .line 126
    iget-object v4, v0, Lr/o;->a:[B

    .line 127
    .line 128
    iget v0, v0, Lr/o;->c:I

    .line 129
    .line 130
    invoke-virtual {v3, v4, v0}, Lr/o;->E([BI)V

    .line 131
    .line 132
    .line 133
    goto :goto_3

    .line 134
    :catchall_0
    move-exception v0

    .line 135
    goto :goto_2

    .line 136
    :cond_5
    :try_start_1
    invoke-virtual {v4}, Ljava/util/zip/Inflater;->needsDictionary()Z

    .line 137
    .line 138
    .line 139
    move-result v8

    .line 140
    if-nez v8, :cond_7

    .line 141
    .line 142
    invoke-virtual {v4}, Ljava/util/zip/Inflater;->needsInput()Z

    .line 143
    .line 144
    .line 145
    move-result v8

    .line 146
    if-eqz v8, :cond_6

    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_6
    iget-object v8, v0, Lr/o;->a:[B

    .line 150
    .line 151
    array-length v9, v8

    .line 152
    if-ne v7, v9, :cond_4

    .line 153
    .line 154
    array-length v8, v8

    .line 155
    mul-int/2addr v8, v6

    .line 156
    invoke-virtual {v0, v8}, Lr/o;->b(I)V
    :try_end_1
    .catch Ljava/util/zip/DataFormatException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 157
    .line 158
    .line 159
    goto :goto_0

    .line 160
    :catch_0
    :cond_7
    :goto_1
    invoke-virtual {v4}, Ljava/util/zip/Inflater;->reset()V

    .line 161
    .line 162
    .line 163
    goto :goto_3

    .line 164
    :goto_2
    invoke-virtual {v4}, Ljava/util/zip/Inflater;->reset()V

    .line 165
    .line 166
    .line 167
    throw v0

    .line 168
    :cond_8
    :goto_3
    iput v5, v2, Lt0/a;->d:I

    .line 169
    .line 170
    iget-object v0, v2, Lt0/a;->b:[I

    .line 171
    .line 172
    iget-object v4, v2, Lt0/a;->a:Lr/o;

    .line 173
    .line 174
    iput v5, v2, Lt0/a;->e:I

    .line 175
    .line 176
    iput v5, v2, Lt0/a;->f:I

    .line 177
    .line 178
    iput v5, v2, Lt0/a;->g:I

    .line 179
    .line 180
    iput v5, v2, Lt0/a;->h:I

    .line 181
    .line 182
    iput v5, v2, Lt0/a;->i:I

    .line 183
    .line 184
    invoke-virtual {v4, v5}, Lr/o;->D(I)V

    .line 185
    .line 186
    .line 187
    iput-boolean v5, v2, Lt0/a;->c:Z

    .line 188
    .line 189
    new-instance v8, Ljava/util/ArrayList;

    .line 190
    .line 191
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 192
    .line 193
    .line 194
    :goto_4
    invoke-virtual {v3}, Lr/o;->a()I

    .line 195
    .line 196
    .line 197
    move-result v7

    .line 198
    const/4 v9, 0x3

    .line 199
    if-lt v7, v9, :cond_1c

    .line 200
    .line 201
    iget v7, v3, Lr/o;->c:I

    .line 202
    .line 203
    invoke-virtual {v3}, Lr/o;->u()I

    .line 204
    .line 205
    .line 206
    move-result v10

    .line 207
    invoke-virtual {v3}, Lr/o;->A()I

    .line 208
    .line 209
    .line 210
    move-result v11

    .line 211
    iget v12, v3, Lr/o;->b:I

    .line 212
    .line 213
    add-int/2addr v12, v11

    .line 214
    if-le v12, v7, :cond_9

    .line 215
    .line 216
    invoke-virtual {v3, v7}, Lr/o;->G(I)V

    .line 217
    .line 218
    .line 219
    move v15, v5

    .line 220
    const/4 v13, 0x0

    .line 221
    goto/16 :goto_10

    .line 222
    .line 223
    :cond_9
    const/16 v7, 0x80

    .line 224
    .line 225
    if-eq v10, v7, :cond_13

    .line 226
    .line 227
    packed-switch v10, :pswitch_data_0

    .line 228
    .line 229
    .line 230
    goto/16 :goto_7

    .line 231
    .line 232
    :pswitch_0
    const/16 v7, 0x13

    .line 233
    .line 234
    if-ge v11, v7, :cond_a

    .line 235
    .line 236
    goto/16 :goto_7

    .line 237
    .line 238
    :cond_a
    invoke-virtual {v3}, Lr/o;->A()I

    .line 239
    .line 240
    .line 241
    move-result v7

    .line 242
    iput v7, v2, Lt0/a;->d:I

    .line 243
    .line 244
    invoke-virtual {v3}, Lr/o;->A()I

    .line 245
    .line 246
    .line 247
    move-result v7

    .line 248
    iput v7, v2, Lt0/a;->e:I

    .line 249
    .line 250
    const/16 v7, 0xb

    .line 251
    .line 252
    invoke-virtual {v3, v7}, Lr/o;->H(I)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v3}, Lr/o;->A()I

    .line 256
    .line 257
    .line 258
    move-result v7

    .line 259
    iput v7, v2, Lt0/a;->f:I

    .line 260
    .line 261
    invoke-virtual {v3}, Lr/o;->A()I

    .line 262
    .line 263
    .line 264
    move-result v7

    .line 265
    iput v7, v2, Lt0/a;->g:I

    .line 266
    .line 267
    goto/16 :goto_7

    .line 268
    .line 269
    :pswitch_1
    const/4 v10, 0x4

    .line 270
    if-ge v11, v10, :cond_b

    .line 271
    .line 272
    goto/16 :goto_7

    .line 273
    .line 274
    :cond_b
    invoke-virtual {v3, v9}, Lr/o;->H(I)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v3}, Lr/o;->u()I

    .line 278
    .line 279
    .line 280
    move-result v9

    .line 281
    and-int/2addr v7, v9

    .line 282
    if-eqz v7, :cond_c

    .line 283
    .line 284
    const/4 v14, 0x1

    .line 285
    goto :goto_5

    .line 286
    :cond_c
    move v14, v5

    .line 287
    :goto_5
    add-int/lit8 v7, v11, -0x4

    .line 288
    .line 289
    if-eqz v14, :cond_f

    .line 290
    .line 291
    const/4 v9, 0x7

    .line 292
    if-ge v7, v9, :cond_d

    .line 293
    .line 294
    goto/16 :goto_7

    .line 295
    .line 296
    :cond_d
    invoke-virtual {v3}, Lr/o;->x()I

    .line 297
    .line 298
    .line 299
    move-result v7

    .line 300
    if-ge v7, v10, :cond_e

    .line 301
    .line 302
    goto/16 :goto_7

    .line 303
    .line 304
    :cond_e
    invoke-virtual {v3}, Lr/o;->A()I

    .line 305
    .line 306
    .line 307
    move-result v9

    .line 308
    iput v9, v2, Lt0/a;->h:I

    .line 309
    .line 310
    invoke-virtual {v3}, Lr/o;->A()I

    .line 311
    .line 312
    .line 313
    move-result v9

    .line 314
    iput v9, v2, Lt0/a;->i:I

    .line 315
    .line 316
    add-int/lit8 v7, v7, -0x4

    .line 317
    .line 318
    invoke-virtual {v4, v7}, Lr/o;->D(I)V

    .line 319
    .line 320
    .line 321
    add-int/lit8 v7, v11, -0xb

    .line 322
    .line 323
    :cond_f
    iget v9, v4, Lr/o;->b:I

    .line 324
    .line 325
    iget v10, v4, Lr/o;->c:I

    .line 326
    .line 327
    if-ge v9, v10, :cond_12

    .line 328
    .line 329
    if-lez v7, :cond_12

    .line 330
    .line 331
    sub-int/2addr v10, v9

    .line 332
    invoke-static {v7, v10}, Ljava/lang/Math;->min(II)I

    .line 333
    .line 334
    .line 335
    move-result v7

    .line 336
    iget-object v10, v4, Lr/o;->a:[B

    .line 337
    .line 338
    invoke-virtual {v3, v10, v9, v7}, Lr/o;->f([BII)V

    .line 339
    .line 340
    .line 341
    add-int/2addr v9, v7

    .line 342
    invoke-virtual {v4, v9}, Lr/o;->G(I)V

    .line 343
    .line 344
    .line 345
    goto/16 :goto_7

    .line 346
    .line 347
    :pswitch_2
    rem-int/lit8 v9, v11, 0x5

    .line 348
    .line 349
    if-eq v9, v6, :cond_10

    .line 350
    .line 351
    goto :goto_7

    .line 352
    :cond_10
    invoke-virtual {v3, v6}, Lr/o;->H(I)V

    .line 353
    .line 354
    .line 355
    invoke-static {v0, v5}, Ljava/util/Arrays;->fill([II)V

    .line 356
    .line 357
    .line 358
    div-int/lit8 v11, v11, 0x5

    .line 359
    .line 360
    move v9, v5

    .line 361
    :goto_6
    if-ge v9, v11, :cond_11

    .line 362
    .line 363
    invoke-virtual {v3}, Lr/o;->u()I

    .line 364
    .line 365
    .line 366
    move-result v10

    .line 367
    invoke-virtual {v3}, Lr/o;->u()I

    .line 368
    .line 369
    .line 370
    move-result v15

    .line 371
    invoke-virtual {v3}, Lr/o;->u()I

    .line 372
    .line 373
    .line 374
    move-result v16

    .line 375
    invoke-virtual {v3}, Lr/o;->u()I

    .line 376
    .line 377
    .line 378
    move-result v17

    .line 379
    invoke-virtual {v3}, Lr/o;->u()I

    .line 380
    .line 381
    .line 382
    move-result v18

    .line 383
    move/from16 p2, v7

    .line 384
    .line 385
    int-to-double v6, v15

    .line 386
    add-int/lit8 v15, v16, -0x80

    .line 387
    .line 388
    int-to-double v13, v15

    .line 389
    const-wide v15, 0x3ff66e978d4fdf3bL    # 1.402

    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    mul-double/2addr v15, v13

    .line 395
    move-wide/from16 v20, v6

    .line 396
    .line 397
    add-double v5, v15, v20

    .line 398
    .line 399
    double-to-int v5, v5

    .line 400
    add-int/lit8 v6, v17, -0x80

    .line 401
    .line 402
    int-to-double v6, v6

    .line 403
    const-wide v15, 0x3fd60663c74fb54aL    # 0.34414

    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    mul-double/2addr v15, v6

    .line 409
    sub-double v15, v20, v15

    .line 410
    .line 411
    const-wide v22, 0x3fe6da3c21187e7cL    # 0.71414

    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    mul-double v13, v13, v22

    .line 417
    .line 418
    sub-double v13, v15, v13

    .line 419
    .line 420
    double-to-int v13, v13

    .line 421
    const-wide v14, 0x3ffc5a1cac083127L    # 1.772

    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    mul-double/2addr v6, v14

    .line 427
    add-double v6, v6, v20

    .line 428
    .line 429
    double-to-int v6, v6

    .line 430
    shl-int/lit8 v7, v18, 0x18

    .line 431
    .line 432
    const/16 v14, 0xff

    .line 433
    .line 434
    const/4 v15, 0x0

    .line 435
    invoke-static {v5, v15, v14}, Lr/w;->i(III)I

    .line 436
    .line 437
    .line 438
    move-result v5

    .line 439
    shl-int/lit8 v5, v5, 0x10

    .line 440
    .line 441
    or-int/2addr v5, v7

    .line 442
    invoke-static {v13, v15, v14}, Lr/w;->i(III)I

    .line 443
    .line 444
    .line 445
    move-result v7

    .line 446
    shl-int/lit8 v7, v7, 0x8

    .line 447
    .line 448
    or-int/2addr v5, v7

    .line 449
    invoke-static {v6, v15, v14}, Lr/w;->i(III)I

    .line 450
    .line 451
    .line 452
    move-result v6

    .line 453
    or-int/2addr v5, v6

    .line 454
    aput v5, v0, v10

    .line 455
    .line 456
    add-int/lit8 v9, v9, 0x1

    .line 457
    .line 458
    move/from16 v7, p2

    .line 459
    .line 460
    const/4 v5, 0x0

    .line 461
    const/4 v6, 0x2

    .line 462
    goto :goto_6

    .line 463
    :cond_11
    const/4 v5, 0x1

    .line 464
    iput-boolean v5, v2, Lt0/a;->c:Z

    .line 465
    .line 466
    :cond_12
    :goto_7
    const/4 v13, 0x0

    .line 467
    const/4 v15, 0x0

    .line 468
    goto/16 :goto_f

    .line 469
    .line 470
    :cond_13
    iget v5, v2, Lt0/a;->d:I

    .line 471
    .line 472
    if-eqz v5, :cond_1a

    .line 473
    .line 474
    iget v5, v2, Lt0/a;->e:I

    .line 475
    .line 476
    if-eqz v5, :cond_1a

    .line 477
    .line 478
    iget v5, v2, Lt0/a;->h:I

    .line 479
    .line 480
    if-eqz v5, :cond_1a

    .line 481
    .line 482
    iget v5, v2, Lt0/a;->i:I

    .line 483
    .line 484
    if-eqz v5, :cond_1a

    .line 485
    .line 486
    iget v5, v4, Lr/o;->c:I

    .line 487
    .line 488
    if-eqz v5, :cond_1a

    .line 489
    .line 490
    iget v6, v4, Lr/o;->b:I

    .line 491
    .line 492
    if-ne v6, v5, :cond_1a

    .line 493
    .line 494
    iget-boolean v5, v2, Lt0/a;->c:Z

    .line 495
    .line 496
    if-nez v5, :cond_14

    .line 497
    .line 498
    goto/16 :goto_d

    .line 499
    .line 500
    :cond_14
    const/4 v15, 0x0

    .line 501
    invoke-virtual {v4, v15}, Lr/o;->G(I)V

    .line 502
    .line 503
    .line 504
    iget v5, v2, Lt0/a;->h:I

    .line 505
    .line 506
    iget v6, v2, Lt0/a;->i:I

    .line 507
    .line 508
    mul-int/2addr v5, v6

    .line 509
    new-array v6, v5, [I

    .line 510
    .line 511
    const/4 v15, 0x0

    .line 512
    :cond_15
    :goto_8
    if-ge v15, v5, :cond_19

    .line 513
    .line 514
    invoke-virtual {v4}, Lr/o;->u()I

    .line 515
    .line 516
    .line 517
    move-result v7

    .line 518
    if-eqz v7, :cond_16

    .line 519
    .line 520
    add-int/lit8 v9, v15, 0x1

    .line 521
    .line 522
    aget v7, v0, v7

    .line 523
    .line 524
    aput v7, v6, v15

    .line 525
    .line 526
    :goto_9
    move v15, v9

    .line 527
    goto :goto_8

    .line 528
    :cond_16
    invoke-virtual {v4}, Lr/o;->u()I

    .line 529
    .line 530
    .line 531
    move-result v7

    .line 532
    if-eqz v7, :cond_15

    .line 533
    .line 534
    and-int/lit8 v9, v7, 0x40

    .line 535
    .line 536
    if-nez v9, :cond_17

    .line 537
    .line 538
    and-int/lit8 v9, v7, 0x3f

    .line 539
    .line 540
    goto :goto_a

    .line 541
    :cond_17
    and-int/lit8 v9, v7, 0x3f

    .line 542
    .line 543
    shl-int/lit8 v9, v9, 0x8

    .line 544
    .line 545
    invoke-virtual {v4}, Lr/o;->u()I

    .line 546
    .line 547
    .line 548
    move-result v10

    .line 549
    or-int/2addr v9, v10

    .line 550
    :goto_a
    and-int/lit16 v7, v7, 0x80

    .line 551
    .line 552
    if-nez v7, :cond_18

    .line 553
    .line 554
    const/16 v19, 0x0

    .line 555
    .line 556
    aget v7, v0, v19

    .line 557
    .line 558
    goto :goto_b

    .line 559
    :cond_18
    invoke-virtual {v4}, Lr/o;->u()I

    .line 560
    .line 561
    .line 562
    move-result v7

    .line 563
    aget v7, v0, v7

    .line 564
    .line 565
    :goto_b
    add-int/2addr v9, v15

    .line 566
    invoke-static {v6, v15, v9, v7}, Ljava/util/Arrays;->fill([IIII)V

    .line 567
    .line 568
    .line 569
    goto :goto_9

    .line 570
    :cond_19
    iget v5, v2, Lt0/a;->h:I

    .line 571
    .line 572
    iget v7, v2, Lt0/a;->i:I

    .line 573
    .line 574
    sget-object v9, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 575
    .line 576
    invoke-static {v6, v5, v7, v9}, Landroid/graphics/Bitmap;->createBitmap([IIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 577
    .line 578
    .line 579
    move-result-object v24

    .line 580
    iget v5, v2, Lt0/a;->f:I

    .line 581
    .line 582
    int-to-float v5, v5

    .line 583
    iget v6, v2, Lt0/a;->d:I

    .line 584
    .line 585
    int-to-float v6, v6

    .line 586
    div-float v28, v5, v6

    .line 587
    .line 588
    iget v5, v2, Lt0/a;->g:I

    .line 589
    .line 590
    int-to-float v5, v5

    .line 591
    iget v7, v2, Lt0/a;->e:I

    .line 592
    .line 593
    int-to-float v7, v7

    .line 594
    div-float v25, v5, v7

    .line 595
    .line 596
    iget v5, v2, Lt0/a;->h:I

    .line 597
    .line 598
    int-to-float v5, v5

    .line 599
    div-float v32, v5, v6

    .line 600
    .line 601
    iget v5, v2, Lt0/a;->i:I

    .line 602
    .line 603
    int-to-float v5, v5

    .line 604
    div-float v33, v5, v7

    .line 605
    .line 606
    new-instance v20, Lq/b;

    .line 607
    .line 608
    const/16 v21, 0x0

    .line 609
    .line 610
    const/16 v26, 0x0

    .line 611
    .line 612
    const/16 v27, 0x0

    .line 613
    .line 614
    const/16 v29, 0x0

    .line 615
    .line 616
    const/high16 v30, -0x80000000

    .line 617
    .line 618
    const v31, -0x800001

    .line 619
    .line 620
    .line 621
    const/16 v34, 0x0

    .line 622
    .line 623
    const/high16 v35, -0x1000000

    .line 624
    .line 625
    const/16 v37, 0x0

    .line 626
    .line 627
    move-object/from16 v22, v21

    .line 628
    .line 629
    move-object/from16 v23, v21

    .line 630
    .line 631
    move/from16 v36, v30

    .line 632
    .line 633
    invoke-direct/range {v20 .. v37}, Lq/b;-><init>(Ljava/lang/CharSequence;Landroid/text/Layout$Alignment;Landroid/text/Layout$Alignment;Landroid/graphics/Bitmap;FIIFIIFFFZIIF)V

    .line 634
    .line 635
    .line 636
    move-object/from16 v13, v20

    .line 637
    .line 638
    :goto_c
    const/4 v15, 0x0

    .line 639
    goto :goto_e

    .line 640
    :cond_1a
    :goto_d
    const/4 v13, 0x0

    .line 641
    goto :goto_c

    .line 642
    :goto_e
    iput v15, v2, Lt0/a;->d:I

    .line 643
    .line 644
    iput v15, v2, Lt0/a;->e:I

    .line 645
    .line 646
    iput v15, v2, Lt0/a;->f:I

    .line 647
    .line 648
    iput v15, v2, Lt0/a;->g:I

    .line 649
    .line 650
    iput v15, v2, Lt0/a;->h:I

    .line 651
    .line 652
    iput v15, v2, Lt0/a;->i:I

    .line 653
    .line 654
    invoke-virtual {v4, v15}, Lr/o;->D(I)V

    .line 655
    .line 656
    .line 657
    iput-boolean v15, v2, Lt0/a;->c:Z

    .line 658
    .line 659
    :goto_f
    invoke-virtual {v3, v12}, Lr/o;->G(I)V

    .line 660
    .line 661
    .line 662
    :goto_10
    if-eqz v13, :cond_1b

    .line 663
    .line 664
    invoke-virtual {v8, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 665
    .line 666
    .line 667
    :cond_1b
    move v5, v15

    .line 668
    const/4 v6, 0x2

    .line 669
    goto/16 :goto_4

    .line 670
    .line 671
    :cond_1c
    new-instance v7, Lq0/a;

    .line 672
    .line 673
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    invoke-direct/range {v7 .. v12}, Lq0/a;-><init>(Ljava/util/List;JJ)V

    .line 684
    .line 685
    .line 686
    move-object/from16 v0, p5

    .line 687
    .line 688
    invoke-interface {v0, v7}, Lr/c;->accept(Ljava/lang/Object;)V

    .line 689
    .line 690
    .line 691
    return-void

    .line 692
    nop

    .line 693
    :pswitch_data_0
    .packed-switch 0x14
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public h()I
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    return v0
.end method

.method public i(Ljava/util/List;)Lz/b;
    .locals 8

    .line 1
    iget-object v0, p0, LL/T;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/HashMap;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LL/T;->a(Ljava/util/List;)Ljava/util/ArrayList;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x2

    .line 14
    if-ge v1, v2, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-static {p1, v0}, LS0/r;->i(Ljava/util/AbstractCollection;Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lz/b;

    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_0
    new-instance v1, LH/k;

    .line 25
    .line 26
    const/16 v2, 0xc

    .line 27
    .line 28
    invoke-direct {v1, v2}, LH/k;-><init>(I)V

    .line 29
    .line 30
    .line 31
    invoke-static {p1, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 32
    .line 33
    .line 34
    new-instance v1, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 37
    .line 38
    .line 39
    const/4 v2, 0x0

    .line 40
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    check-cast v3, Lz/b;

    .line 45
    .line 46
    iget v3, v3, Lz/b;->c:I

    .line 47
    .line 48
    move v4, v2

    .line 49
    :goto_0
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    if-ge v4, v5, :cond_2

    .line 54
    .line 55
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    check-cast v5, Lz/b;

    .line 60
    .line 61
    iget v6, v5, Lz/b;->c:I

    .line 62
    .line 63
    if-eq v3, v6, :cond_1

    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    const/4 v4, 0x1

    .line 70
    if-ne v3, v4, :cond_2

    .line 71
    .line 72
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    check-cast p1, Lz/b;

    .line 77
    .line 78
    return-object p1

    .line 79
    :cond_1
    new-instance v6, Landroid/util/Pair;

    .line 80
    .line 81
    iget-object v7, v5, Lz/b;->b:Ljava/lang/String;

    .line 82
    .line 83
    iget v5, v5, Lz/b;->d:I

    .line 84
    .line 85
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    invoke-direct {v6, v7, v5}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    add-int/lit8 v4, v4, 0x1

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_2
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    check-cast v3, Lz/b;

    .line 103
    .line 104
    if-nez v3, :cond_6

    .line 105
    .line 106
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    invoke-virtual {p1, v2, v3}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    move v3, v2

    .line 115
    move v4, v3

    .line 116
    :goto_1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 117
    .line 118
    .line 119
    move-result v5

    .line 120
    if-ge v3, v5, :cond_3

    .line 121
    .line 122
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    check-cast v5, Lz/b;

    .line 127
    .line 128
    iget v5, v5, Lz/b;->d:I

    .line 129
    .line 130
    add-int/2addr v4, v5

    .line 131
    add-int/lit8 v3, v3, 0x1

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_3
    iget-object v3, p0, LL/T;->m:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast v3, Ljava/util/Random;

    .line 137
    .line 138
    invoke-virtual {v3, v4}, Ljava/util/Random;->nextInt(I)I

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    move v4, v2

    .line 143
    :goto_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 144
    .line 145
    .line 146
    move-result v5

    .line 147
    if-ge v2, v5, :cond_5

    .line 148
    .line 149
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    check-cast v5, Lz/b;

    .line 154
    .line 155
    iget v6, v5, Lz/b;->d:I

    .line 156
    .line 157
    add-int/2addr v4, v6

    .line 158
    if-ge v3, v4, :cond_4

    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_5
    invoke-static {p1}, LS0/r;->j(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    move-object v5, p1

    .line 169
    check-cast v5, Lz/b;

    .line 170
    .line 171
    :goto_3
    invoke-virtual {v0, v1, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    return-object v5

    .line 175
    :cond_6
    return-object v3
.end method
