package com.omrbranch.pagemanager;

import com.omrbranch.pages.AddFavouritesPage;
import com.omrbranch.pages.AddressPage;
import com.omrbranch.pages.CancelOrderPage;
import com.omrbranch.pages.CategoryCreateOrderPage;
import com.omrbranch.pages.ChangeProfilePicturePage;
import com.omrbranch.pages.CreateFEandCancelPage;
import com.omrbranch.pages.CreateFEandGetBEPage;
import com.omrbranch.pages.LoginPage;
import com.omrbranch.pages.LoginandLogoutPage;
import com.omrbranch.pages.RemoveFavouritesPage;
import com.omrbranch.pages.SearchCreateOrderPage;

public class PageObjectManager {
	
	    private LoginPage loginPage;
	    private AddressPage addressPage;
	    private ChangeProfilePicturePage profilePicPage;
	    private AddFavouritesPage addFavPage;
	    private RemoveFavouritesPage removeFavPage;
	    private SearchCreateOrderPage searchOrderPage;
	    private CategoryCreateOrderPage categoryOrderPage;
	    private CancelOrderPage cancelOrderPage;
	    private LoginandLogoutPage logoutPage;
	    private CreateFEandGetBEPage createGetPage;
	    private CreateFEandCancelPage createCancelPage;

	    public LoginPage getLoginPage() {
	        return (loginPage == null) ? loginPage = new LoginPage() : loginPage;
	    }

	    public AddressPage getAddressPage() {
	        return (addressPage == null) ? addressPage = new AddressPage() : addressPage;
	    }

	    public ChangeProfilePicturePage getProfilePicPage() {
	        return (profilePicPage == null) ? profilePicPage = new ChangeProfilePicturePage() : profilePicPage;
	    }

	    public AddFavouritesPage getAddFavPage() {
	        return (addFavPage == null) ? addFavPage = new AddFavouritesPage() : addFavPage;
	    }

	    public RemoveFavouritesPage getRemoveFavPage() {
	        return (removeFavPage == null) ? removeFavPage = new RemoveFavouritesPage() : removeFavPage;
	    }

	    public SearchCreateOrderPage getSearchOrderPage() {
	        return (searchOrderPage == null) ? searchOrderPage = new SearchCreateOrderPage() : searchOrderPage;
	    }

	    public CategoryCreateOrderPage getCategoryOrderPage() {
	        return (categoryOrderPage == null) ? categoryOrderPage = new CategoryCreateOrderPage() : categoryOrderPage;
	    }

	    public CancelOrderPage getCancelOrderPage() {
	        return (cancelOrderPage == null) ? cancelOrderPage = new CancelOrderPage() : cancelOrderPage;
	    }

	    public LoginandLogoutPage getLogoutPage() {
	        return (logoutPage == null) ? logoutPage = new LoginandLogoutPage() : logoutPage;
	    }

	    public CreateFEandGetBEPage getCreateGetPage() {
	        return (createGetPage == null) ? createGetPage = new CreateFEandGetBEPage() : createGetPage;
	    }

	    public CreateFEandCancelPage getCreateCancelPage() {
	        return (createCancelPage == null) ? createCancelPage = new CreateFEandCancelPage() : createCancelPage;
	    }
	}


