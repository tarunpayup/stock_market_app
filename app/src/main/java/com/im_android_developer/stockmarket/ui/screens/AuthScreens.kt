package com.im_android_developer.stockmarket.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.im_android_developer.stockmarket.R
import kotlinx.coroutines.delay

private enum class AuthScreen {
    Splash,
    Login,
    Signup,
    Otp,
    Success,
    Forgot,
    Home,
    MarketOverview,
    Watchlist,
}

@Composable
fun StockMarketApp() {
    var screen by rememberSaveable { mutableStateOf(AuthScreen.Splash) }

    if (screen == AuthScreen.Splash) {
        LaunchedEffect(Unit) {
            delay(1500)
            screen = AuthScreen.Login
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF080E59)),
    ) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            when (screen) {
                AuthScreen.Splash -> SplashScreen(modifier = Modifier.padding(innerPadding))
                AuthScreen.Login -> LoginScreen(
                    modifier = Modifier.padding(innerPadding),
                    onLogin = { screen = AuthScreen.Otp },
                    onSignupClick = { screen = AuthScreen.Signup },
                    onForgotPasswordClick = { screen = AuthScreen.Forgot },
                )
                AuthScreen.Signup -> SignupScreen(
                    modifier = Modifier.padding(innerPadding),
                    onCreateAccount = { screen = AuthScreen.Otp },
                    onBackToLogin = { screen = AuthScreen.Login },
                )
                AuthScreen.Otp -> OtpVerificationScreen(
                    modifier = Modifier.padding(innerPadding),
                    onVerify = { screen = AuthScreen.Success },
                    onBackToLogin = { screen = AuthScreen.Login },
                )
                AuthScreen.Success -> SuccessScreen(
                    modifier = Modifier.padding(innerPadding),
                    onContinue = { screen = AuthScreen.Home },
                )
                AuthScreen.Forgot -> ForgotPasswordScreen(
                    modifier = Modifier.padding(innerPadding),
                    onSendLink = { screen = AuthScreen.Login },
                    onBackToLogin = { screen = AuthScreen.Login },
                )
                AuthScreen.Home -> HomeScreen(
                    modifier = Modifier.padding(innerPadding),
                )
                AuthScreen.MarketOverview -> MarketOverviewScreen(
                    modifier = Modifier.padding(innerPadding),
                    onBack = { screen = AuthScreen.Home },
                )
                AuthScreen.Watchlist -> WatchlistScreen(
                    modifier = Modifier.padding(innerPadding),
                    onBack = { screen = AuthScreen.Home },
                )
            }
        }
    }
}

@Composable
private fun SplashScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Surface(
            modifier = Modifier
                .height(96.dp)
                .fillMaxWidth(0.4f),
            shape = CircleShape,
        ) {}
        Spacer(modifier = Modifier.height(20.dp))
        Text(text = "StockMarket", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Initializing...")
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LoginScreen(
    modifier: Modifier = Modifier,
    onLogin: () -> Unit,
    onSignupClick: () -> Unit,
    onForgotPasswordClick: () -> Unit,
) {
    var emailOrPhone by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    val isLoginEnabled = emailOrPhone.isNotBlank() && password.length >= 6

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
    ) {
        Text(text = "Welcome back", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = "Login with email or phone")
        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = emailOrPhone,
            onValueChange = { emailOrPhone = it },
            label = { Text("Email or phone") },
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
        ) {
            TextButton(onClick = onForgotPasswordClick) {
                Text(text = "Forgot password?")
            }
        }
        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onLogin,
            modifier = Modifier.fillMaxWidth(),
            enabled = isLoginEnabled,
        ) {
            Text(text = "Login")
        }
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
        ) {
            Text(text = "New here?")
            TextButton(onClick = onSignupClick) {
                Text(text = "Create account")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SignupScreen(
    modifier: Modifier = Modifier,
    onCreateAccount: () -> Unit,
    onBackToLogin: () -> Unit,
) {
    var fullName by rememberSaveable { mutableStateOf("") }
    var emailOrPhone by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var confirmPassword by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
    ) {
        Text(text = "Create account", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = "Sign up to start investing")
        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = fullName,
            onValueChange = { fullName = it },
            label = { Text("Full name") },
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = emailOrPhone,
            onValueChange = { emailOrPhone = it },
            label = { Text("Email or phone") },
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            label = { Text("Confirm password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onCreateAccount,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(text = "Create account")
        }
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
        ) {
            Text(text = "Already have an account?")
            TextButton(onClick = onBackToLogin) {
                Text(text = "Login")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun OtpVerificationScreen(
    modifier: Modifier = Modifier,
    onVerify: () -> Unit,
    onBackToLogin: () -> Unit,
) {
    var otp by rememberSaveable { mutableStateOf("") }
    var secondsLeft by rememberSaveable { mutableStateOf(30) }
    val isOtpValid = otp.length == 6
    val canResend = secondsLeft == 0

    LaunchedEffect(secondsLeft) {
        if (secondsLeft > 0) {
            delay(1000)
            secondsLeft -= 1
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
    ) {
        Text(text = "Verify OTP", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = "Enter the 6-digit code sent to your phone/email")
        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = otp,
            onValueChange = { otp = it.filter { char -> char.isDigit() }.take(6) },
            label = { Text("OTP") },
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(text = if (canResend) "Didn’t get a code?" else "Resend in ${secondsLeft}s")
            TextButton(
                onClick = { secondsLeft = 30 },
                enabled = canResend,
            ) {
                Text(text = "Resend")
            }
        }
        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onVerify,
            modifier = Modifier.fillMaxWidth(),
            enabled = isOtpValid,
        ) {
            Text(text = "Verify")
        }
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
        ) {
            TextButton(onClick = onBackToLogin) {
                Text(text = "Back to login")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ForgotPasswordScreen(
    modifier: Modifier = Modifier,
    onSendLink: () -> Unit,
    onBackToLogin: () -> Unit,
) {
    var emailOrPhone by rememberSaveable { mutableStateOf("") }
    val canSend = emailOrPhone.isNotBlank()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
    ) {
        Text(text = "Reset password", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = "We’ll send a reset link or OTP")
        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = emailOrPhone,
            onValueChange = { emailOrPhone = it },
            label = { Text("Email or phone") },
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onSendLink,
            modifier = Modifier.fillMaxWidth(),
            enabled = canSend,
        ) {
            Text(text = "Send reset")
        }
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
        ) {
            TextButton(onClick = onBackToLogin) {
                Text(text = "Back to login")
            }
        }
    }
}

@Composable
private fun SuccessScreen(
    modifier: Modifier = Modifier,
    onContinue: () -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(text = "Verified", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Your account is ready")
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = onContinue) {
            Text(text = "Continue")
        }
    }
}

@Composable
private fun HomeScreen(
    modifier: Modifier = Modifier,
) {
    val indexCards = listOf(
        Triple("Nifty 50", "25,571.25", "+116.90(0.46%)"),
        Triple("Sensex", "82,814.25", "+316.67(0.38%)"),
        Triple("Bank Nifty", "61,172.00", "+432.45(0.71%)"),
    )
    val exploreTabs = listOf("Explore", "Holdings", "Positions", "Orders")
    var selectedTab by rememberSaveable { mutableStateOf("Explore") }
    val mostTraded = listOf(
        StockCard(R.drawable.ic_stock_logo, "Reliance", "Rs. 2,734.40", "+12.40 (0.46%)"),
        StockCard(R.drawable.ic_stock_logo, "TCS", "Rs. 4,152.10", "+18.35 (0.44%)"),
        StockCard(R.drawable.ic_stock_logo, "Infosys", "Rs. 1,682.55", "-9.20 (0.54%)"),
        StockCard(R.drawable.ic_stock_logo, "HDFC Bank", "Rs. 1,512.35", "+6.10 (0.40%)"),
        StockCard(R.drawable.ic_stock_logo, "ICICI Bank", "Rs. 1,098.20", "+5.25 (0.48%)"),
        StockCard(R.drawable.ic_stock_logo, "ITC", "Rs. 455.60", "+2.05 (0.45%)"),
        StockCard(R.drawable.ic_stock_logo, "SBI", "Rs. 758.15", "+4.80 (0.64%)"),
        StockCard(R.drawable.ic_stock_logo, "L&T", "Rs. 3,482.00", "+22.75 (0.66%)"),
        StockCard(R.drawable.ic_stock_logo, "Axis Bank", "Rs. 1,090.75", "-3.10 (0.28%)"),
        StockCard(R.drawable.ic_stock_logo, "Bharti Airtel", "Rs. 1,282.45", "+7.60 (0.60%)"),
    )
    val holdingsList = listOf(
        StockCard(R.drawable.ic_stock_logo, "RELIANCE", "Rs. 2,734.40", "+12.40 (0.46%)"),
        StockCard(R.drawable.ic_stock_logo, "TCS", "Rs. 4,152.10", "+18.35 (0.44%)"),
        StockCard(R.drawable.ic_stock_logo, "INFY", "Rs. 1,682.55", "-9.20 (0.54%)"),
        StockCard(R.drawable.ic_stock_logo, "HDFCBANK", "Rs. 1,512.35", "+6.10 (0.40%)"),
        StockCard(R.drawable.ic_stock_logo, "ICICIBANK", "Rs. 1,098.20", "+5.25 (0.48%)"),
        StockCard(R.drawable.ic_stock_logo, "ITC", "Rs. 455.60", "+2.05 (0.45%)"),
        StockCard(R.drawable.ic_stock_logo, "SBIN", "Rs. 758.15", "+4.80 (0.64%)"),
        StockCard(R.drawable.ic_stock_logo, "LT", "Rs. 3,482.00", "+22.75 (0.66%)"),
        StockCard(R.drawable.ic_stock_logo, "AXISBANK", "Rs. 1,090.75", "-3.10 (0.28%)"),
        StockCard(R.drawable.ic_stock_logo, "BHARTIARTL", "Rs. 1,282.45", "+7.60 (0.60%)"),
        StockCard(R.drawable.ic_stock_logo, "MARUTI", "Rs. 11,120.50", "+64.00 (0.58%)"),
        StockCard(R.drawable.ic_stock_logo, "ADANIPORTS", "Rs. 1,238.30", "-12.40 (0.99%)"),
        StockCard(R.drawable.ic_stock_logo, "KOTAKBANK", "Rs. 1,742.60", "+9.10 (0.52%)"),
        StockCard(R.drawable.ic_stock_logo, "SUNPHARMA", "Rs. 1,438.90", "-6.80 (0.47%)"),
        StockCard(R.drawable.ic_stock_logo, "ULTRACEMCO", "Rs. 10,120.75", "+44.25 (0.44%)"),
        StockCard(R.drawable.ic_stock_logo, "WIPRO", "Rs. 512.35", "-2.65 (0.51%)"),
        StockCard(R.drawable.ic_stock_logo, "TATAMOTORS", "Rs. 982.70", "+7.90 (0.81%)"),
        StockCard(R.drawable.ic_stock_logo, "NTPC", "Rs. 338.20", "+1.80 (0.53%)"),
        StockCard(R.drawable.ic_stock_logo, "POWERGRID", "Rs. 298.45", "-1.35 (0.45%)"),
        StockCard(R.drawable.ic_stock_logo, "ONGC", "Rs. 274.10", "+2.20 (0.81%)"),
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
    ) {
        Text(text = "Dashboard", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(indexCards) { (title, value, change) ->
                Card(
                    modifier = Modifier
                        .width(190.dp)
                        .height(90.dp),
                    border = androidx.compose.foundation.BorderStroke(2.dp, Color.White),
                    colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Text(text = title,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.sp,
                            color = Color.White)
                        Spacer(modifier = Modifier.height(1.dp))
                        Text(text = value, fontSize = 12.sp, color = Color.White)
                        Text(text = change, color = Color(0xFF1B8A3A), fontSize = 11.sp)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            exploreTabs.forEach { label ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    TextButton(onClick = { selectedTab = label }) {
                        Text(
                            text = label,
                            color = Color.White,
                            fontWeight = if (selectedTab == label) FontWeight.SemiBold else FontWeight.Normal,
                        )
                    }
                    Box(
                        modifier = Modifier
                            .height(2.dp)
                            .width(36.dp)
                            .background(if (selectedTab == label) Color.White else Color.Transparent),
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(2.dp))
        HorizontalDivider(
            color = Color(0xFF4D4C4B),
        )
        Spacer(modifier = Modifier.height(20.dp))

        when (selectedTab) {
            "Explore" -> {
                Text(text = "Most Traded on E-Market", fontWeight = FontWeight.Bold, color = Color.White)
                Spacer(modifier = Modifier.height(12.dp))

                LazyVerticalGrid(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(bottom = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(mostTraded) { stock ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(1f),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color.White),
                            colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Image(
                                    painter = painterResource(id = stock.logoRes),
                                    contentDescription = "${stock.name} logo",
                                    modifier = Modifier
                                        .size(42.dp)
                                        .clip(RoundedCornerShape(20.dp)),
                                    contentScale = ContentScale.Crop,
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(text = stock.name, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color.White)
                                Text(text = stock.price, fontSize = 12.sp, color = Color.White)
                                Text(
                                    text = stock.change,
                                    color = if (stock.change.startsWith("-")) Color(0xFFD32F2F) else Color(0xFF1B8A3A),
                                    fontSize = 12.sp,
                                )
                            }
                        }
                    }
                }
            }
            "Holdings" -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 12.dp),
                ) {
                    item { Spacer(modifier = Modifier.height(12.dp)) }
                    item {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF424242)),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1C)),
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = "HOLDINGS (5)",
                                    color = Color(0xFF9E9E9E),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = "Rs. 2,48,300",
                                    color = Color.White,
                                    fontSize = 28.sp,
                                    fontWeight = FontWeight.SemiBold,
                                )
                                Spacer(modifier = Modifier.height(16.dp))
                                HorizontalDivider(color = Color(0xFF2E2E2E))
                                Spacer(modifier = Modifier.height(12.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                ) {
                                    Text(
                                        text = "1D returns",
                                        color = Color(0xFF9E9E9E),
                                        fontSize = 12.sp,
                                    )
                                    Text(text = "Rs. 43234.22 (44.7%)", color = Color.White, fontSize = 12.sp)
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                ) {
                                    Text(text = "Total Returns", color = Color(0xFF9E9E9E), fontSize = 12.sp)
                                    Text(text = "Rs. 1,23,456.78 (12.3%)", color = Color.White, fontSize = 12.sp)
                                }
                            }
                        }
                    }
                    item { Spacer(modifier = Modifier.height(8.dp)) }
                    item {
                        Text(
                            text = "My Holdings",
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            fontSize = 16.sp,
                        )
                    }
                    item { Spacer(modifier = Modifier.height(8.dp)) }

                    items(holdingsList) { stock ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1C)),
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Image(
                                    painter = painterResource(id = stock.logoRes),
                                    contentDescription = "${stock.name} logo",
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(RoundedCornerShape(12.dp)),
                                    contentScale = ContentScale.Crop,
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = stock.name,
                                        color = Color.White,
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 16.sp,
                                    )
                                }
                                Column(horizontalAlignment = Alignment.End) {
                                    Text(text = stock.price, color = Color.White, fontWeight = FontWeight.SemiBold)
                                    Text(
                                        text = stock.change,
                                        color = if (stock.change.startsWith("-")) Color(0xFFD32F2F) else Color(0xFF1B8A3A),
                                        fontSize = 12.sp,
                                    )
                                }
                            }
                        }
                    }
                }
            }
            "Positions" -> {
                Text(text = "Positions", fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(12.dp))
                Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "Open positions")
                        Text(text = "NIFTY 50  2 lots  +Rs. 420")
                        Text(text = "BANKNIFTY 1 lot   -Rs. 180")
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "Closed positions")
                        Text(text = "SBIN  100 qty  +Rs. 650")
                        Text(text = "ITC   200 qty  +Rs. 220")
                    }
                }
            }
            "Orders" -> {
                Text(text = "Orders", fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(12.dp))
                Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "Pending")
                        Text(text = "BUY  HDFCBANK  10 qty  LIMIT")
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "Executed")
                        Text(text = "SELL  TCS  4 qty  MARKET")
                        Text(text = "BUY   LT   2 qty  MARKET")
                    }
                }
            }
        }
    }
}

private data class StockCard(
    val logoRes: Int,
    val name: String,
    val price: String,
    val change: String,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MarketOverviewScreen(
    modifier: Modifier = Modifier,
    onBack: () -> Unit,
) {
    val timeFilters = listOf("1D", "1W", "1M", "3M", "1Y")
    val sections = listOf("Indices", "Gainers", "Losers")
    var selectedFilter by rememberSaveable { mutableStateOf("1D") }
    var selectedSection by rememberSaveable { mutableStateOf("Indices") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
    ) {
        Text(text = "Market overview", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(timeFilters) { label ->
                FilterChip(
                    selected = selectedFilter == label,
                    onClick = { selectedFilter = label },
                    label = { Text(text = label) },
                    colors = FilterChipDefaults.filterChipColors(),
                )
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(sections) { label ->
                FilterChip(
                    selected = selectedSection == label,
                    onClick = { selectedSection = label },
                    label = { Text(text = label) },
                    colors = FilterChipDefaults.filterChipColors(),
                )
            }
        }
        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(),
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "Indices", fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "S&P 500   4,890   +0.8%")
                Text(text = "NASDAQ    15,420  +1.1%")
                Text(text = "DOW       38,110  +0.3%")
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(),
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "Top gainers", fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "AMD   +4.2%")
                Text(text = "SHOP  +3.7%")
                Text(text = "UBER  +3.1%")
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(),
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "Top losers", fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "NFLX  -2.8%")
                Text(text = "BABA  -2.3%")
                Text(text = "DIS   -1.9%")
            }
        }
        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(text = "Back to home")
        }
    }
}

@Composable
private fun WatchlistScreen(
    modifier: Modifier = Modifier,
    onBack: () -> Unit,
) {
    val rows = listOf(
        Triple("AAPL", "Apple Inc.", "+1.2%"),
        Triple("TSLA", "Tesla Inc.", "-0.6%"),
        Triple("NVDA", "NVIDIA Corp.", "+2.1%"),
        Triple("MSFT", "Microsoft", "+0.4%"),
        Triple("AMZN", "Amazon", "-0.2%"),
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
    ) {
        Text(text = "Watchlist", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))

        rows.forEach { (symbol, name, change) ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                colors = CardDefaults.cardColors(),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = symbol, fontWeight = FontWeight.SemiBold)
                        Text(text = name)
                    }
                    Text(text = change)
                }
            }
        }

        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(text = "Back to home")
        }
    }
}
