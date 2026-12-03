.class public final synthetic Lio/flutter/plugin/platform/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lio/flutter/plugin/platform/e;->j:I

    iput-object p3, p0, Lio/flutter/plugin/platform/e;->l:Ljava/lang/Object;

    iput p1, p0, Lio/flutter/plugin/platform/e;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lv/J;IZ)V
    .locals 0

    .line 2
    const/4 p3, 0x2

    iput p3, p0, Lio/flutter/plugin/platform/e;->j:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/flutter/plugin/platform/e;->l:Ljava/lang/Object;

    iput p2, p0, Lio/flutter/plugin/platform/e;->k:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, Lio/flutter/plugin/platform/e;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lio/flutter/plugin/platform/e;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lv/J;

    .line 9
    .line 10
    iget-object v1, v0, Lv/J;->G:Lw/c;

    .line 11
    .line 12
    iget-object v0, v0, Lv/J;->j:[Lv/f;

    .line 13
    .line 14
    iget v2, p0, Lio/flutter/plugin/platform/e;->k:I

    .line 15
    .line 16
    aget-object v0, v0, v2

    .line 17
    .line 18
    iget v0, v0, Lv/f;->k:I

    .line 19
    .line 20
    invoke-virtual {v1}, Lw/c;->I()Lw/a;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v2, Lv/t;

    .line 25
    .line 26
    const/16 v3, 0x14

    .line 27
    .line 28
    invoke-direct {v2, v3}, Lv/t;-><init>(I)V

    .line 29
    .line 30
    .line 31
    const/16 v3, 0x409

    .line 32
    .line 33
    invoke-virtual {v1, v0, v3, v2}, Lw/c;->J(Lw/a;ILr/g;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_0
    iget-object v0, p0, Lio/flutter/plugin/platform/e;->l:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v0, Lv/d;

    .line 40
    .line 41
    iget-object v0, v0, Lv/d;->b:Lv/e;

    .line 42
    .line 43
    const/4 v1, -0x3

    .line 44
    iget v2, p0, Lio/flutter/plugin/platform/e;->k:I

    .line 45
    .line 46
    const/4 v3, -0x2

    .line 47
    const/4 v4, 0x1

    .line 48
    if-eq v2, v1, :cond_3

    .line 49
    .line 50
    if-eq v2, v3, :cond_3

    .line 51
    .line 52
    const/4 v1, 0x2

    .line 53
    const/4 v3, -0x1

    .line 54
    if-eq v2, v3, :cond_1

    .line 55
    .line 56
    if-eq v2, v4, :cond_0

    .line 57
    .line 58
    const-string v0, "AudioFocusManager"

    .line 59
    .line 60
    const-string v1, "Unknown focus change type: "

    .line 61
    .line 62
    invoke-static {v2, v1, v0}, LB/z;->k(ILjava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_0
    invoke-virtual {v0, v1}, Lv/e;->c(I)V

    .line 67
    .line 68
    .line 69
    iget-object v0, v0, Lv/e;->c:Lv/A;

    .line 70
    .line 71
    if-eqz v0, :cond_7

    .line 72
    .line 73
    iget-object v0, v0, Lv/A;->a:Lv/D;

    .line 74
    .line 75
    invoke-virtual {v0}, Lv/D;->o()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    invoke-virtual {v0, v4, v4, v1}, Lv/D;->A(IIZ)V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_1
    iget-object v2, v0, Lv/e;->c:Lv/A;

    .line 84
    .line 85
    if-eqz v2, :cond_2

    .line 86
    .line 87
    iget-object v2, v2, Lv/A;->a:Lv/D;

    .line 88
    .line 89
    invoke-virtual {v2}, Lv/D;->o()Z

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    invoke-virtual {v2, v3, v1, v5}, Lv/D;->A(IIZ)V

    .line 94
    .line 95
    .line 96
    :cond_2
    invoke-virtual {v0}, Lv/e;->a()V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, v4}, Lv/e;->c(I)V

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_3
    if-eq v2, v3, :cond_5

    .line 104
    .line 105
    iget-object v1, v0, Lv/e;->d:Lo/c;

    .line 106
    .line 107
    if-eqz v1, :cond_4

    .line 108
    .line 109
    iget v1, v1, Lo/c;->a:I

    .line 110
    .line 111
    if-ne v1, v4, :cond_4

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_4
    const/4 v1, 0x4

    .line 115
    invoke-virtual {v0, v1}, Lv/e;->c(I)V

    .line 116
    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_5
    :goto_0
    iget-object v1, v0, Lv/e;->c:Lv/A;

    .line 120
    .line 121
    if-eqz v1, :cond_6

    .line 122
    .line 123
    iget-object v1, v1, Lv/A;->a:Lv/D;

    .line 124
    .line 125
    invoke-virtual {v1}, Lv/D;->o()Z

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    const/4 v3, 0x0

    .line 130
    invoke-virtual {v1, v3, v4, v2}, Lv/D;->A(IIZ)V

    .line 131
    .line 132
    .line 133
    :cond_6
    const/4 v1, 0x3

    .line 134
    invoke-virtual {v0, v1}, Lv/e;->c(I)V

    .line 135
    .line 136
    .line 137
    :cond_7
    :goto_1
    return-void

    .line 138
    :pswitch_1
    iget-object v0, p0, Lio/flutter/plugin/platform/e;->l:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast v0, Lio/flutter/plugin/platform/f;

    .line 141
    .line 142
    iget-object v0, v0, Lio/flutter/plugin/platform/f;->b:LE/d;

    .line 143
    .line 144
    iget-object v0, v0, LE/d;->m:Ljava/lang/Object;

    .line 145
    .line 146
    check-cast v0, LC/d;

    .line 147
    .line 148
    iget v1, p0, Lio/flutter/plugin/platform/e;->k:I

    .line 149
    .line 150
    and-int/lit8 v1, v1, 0x4

    .line 151
    .line 152
    const/4 v2, 0x0

    .line 153
    const-string v3, "SystemChrome.systemUIChange"

    .line 154
    .line 155
    if-nez v1, :cond_8

    .line 156
    .line 157
    iget-object v0, v0, LC/d;->k:Ljava/lang/Object;

    .line 158
    .line 159
    check-cast v0, Ll1/i;

    .line 160
    .line 161
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 162
    .line 163
    filled-new-array {v1}, [Ljava/lang/Boolean;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-virtual {v0, v3, v1, v2}, Ll1/i;->a(Ljava/lang/String;Ljava/lang/Object;Lk1/k;)V

    .line 172
    .line 173
    .line 174
    goto :goto_2

    .line 175
    :cond_8
    iget-object v0, v0, LC/d;->k:Ljava/lang/Object;

    .line 176
    .line 177
    check-cast v0, Ll1/i;

    .line 178
    .line 179
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 180
    .line 181
    filled-new-array {v1}, [Ljava/lang/Boolean;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-virtual {v0, v3, v1, v2}, Ll1/i;->a(Ljava/lang/String;Ljava/lang/Object;Lk1/k;)V

    .line 190
    .line 191
    .line 192
    :goto_2
    return-void

    .line 193
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
