package com.nt.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class DataRenderingController {

	// =========================================================================
	// APPROACH 1 (ACTIVE): Taking Map<String, Object> parameter, returning String
	// =========================================================================
	// - Best practice / Most recommended by Spring & Nataraj Sir.
	// - Highly decoupled from Spring framework and Servlet API.
	// - Spring injects 'BindingAwareModelMap' at runtime behind the Map interface.
	// - Model attributes are placed into Request Scope for the JSP to read.
	// - Returns logical view name ("welcome") -> resolved to /WEB-INF/pages/welcome.jsp.
	@RequestMapping("/home")
	public String getHomePage(Map<String, Object> map) {
		System.out.println("Shared memory (Map) runtime class: " + map.getClass());
		
		map.put("Name", "Gokul");
		map.put("Age", 23);
		
		return "welcome";
	}

	/*
	// =========================================================================
	// APPROACH 2: Taking Model (interface) parameter, returning String
	// =========================================================================
	// - 'org.springframework.ui.Model' is a Spring-provided interface.
	// - Works identically to Map, provides helper methods like addAttribute(k, v)
	//   and addAllAttributes(...).
	// - Runtime class injected by Spring is also 'BindingAwareModelMap'.
	@RequestMapping("/home")
	public String getHomePage(Model model) {
		System.out.println("Shared memory (Model) runtime class: " + model.getClass());
		
		model.addAttribute("Name", "Gokul");
		model.addAttribute("Age", 23);
		
		return "welcome";
	}
	*/

	/*
	// =========================================================================
	// APPROACH 3: Taking ModelMap (class) parameter, returning String
	// =========================================================================
	// - 'org.springframework.ui.ModelMap' is a class extending LinkedHashMap<String, Object>.
	// - Gives both Map methods (put, get) and Model helper methods (addAttribute).
	// - Runtime class injected is still 'BindingAwareModelMap' (which extends ModelMap).
	@RequestMapping("/home")
	public String getHomePage(ModelMap modelMap) {
		System.out.println("Shared memory (ModelMap) runtime class: " + modelMap.getClass());
		
		modelMap.addAttribute("Name", "Gokul");
		modelMap.addAttribute("Age", 23);
		// You can also use: modelMap.put("Name", "Gokul");
		
		return "welcome";
	}
	*/

	/*
	// =========================================================================
	// APPROACH 4: Returning ModelAndView (Classic / Legacy Spring MVC style)
	// =========================================================================
	// - 'ModelAndView' holds BOTH model data and the logical view name in one object.
	// - Can use no-arg constructor or parameterized constructors.
	// - Widely used in older Spring MVC codebases.
	@RequestMapping("/home")
	public ModelAndView getHomePage() {
		ModelAndView mav = new ModelAndView();
		
		// Add model attributes
		mav.addObject("Name", "Gokul");
		mav.addObject("Age", 23);
		
		// Set logical view name
		mav.setViewName("welcome");
		
		return mav;
	}
	// Note: Alternative one-liner constructor style:
	// return new ModelAndView("welcome", "Name", "Gokul");
	// Or with a map:
	// Map<String, Object> data = Map.of("Name", "Gokul", "Age", 23);
	// return new ModelAndView("welcome", data);
	*/

	/*
	// =========================================================================
	// APPROACH 5: Returning Map<String, Object> directly (No view name returned)
	// =========================================================================
	// - When the handler method returns Map directly, Spring MVC uses
	//   'DefaultRequestToViewNameTranslator' to derive the logical view name from
	//   the incoming request path.
	// - Request URL: "/home" -> Derived view name: "home" -> looks for /WEB-INF/pages/home.jsp
	@RequestMapping("/home")
	public Map<String, Object> getHomePage() {
		Map<String, Object> map = new HashMap<>();
		map.put("Name", "Gokul");
		map.put("Age", 23);
		return map;
	}
	*/

	/*
	// =========================================================================
	// APPROACH 6: Returning Model or ModelMap directly
	// =========================================================================
	// - Similar to returning Map directly; view name is automatically deduced
	//   from the request URL ("/home" -> "home").
	@RequestMapping("/home")
	public Model getHomePage() {
		Model model = new BindingAwareModelMap();
		model.addAttribute("Name", "Gokul");
		model.addAttribute("Age", 23);
		return model;
	}
	*/

	/*
	// =========================================================================
	// APPROACH 7: Return type 'void' with Model/Map parameter
	// =========================================================================
	// - When return type is void and response is not committed, Spring again
	//   deduces the view name from request URL ("/home" -> "home.jsp").
	@RequestMapping("/home")
	public void getHomePage(Map<String, Object> map) {
		map.put("Name", "Gokul");
		map.put("Age", 23);
	}
	*/

	/*
	// =========================================================================
	// APPROACH 8: Using HttpServletRequest directly (Servlet API style)
	// =========================================================================
	// - Directly using Servlet container API (request.setAttribute).
	// - Nataraj Sir explains this for comparison with pure Servlet programming.
	// - NOT recommended in Spring MVC because it tightly couples the controller
	//   to the Servlet container and makes unit testing difficult.
	@RequestMapping("/home")
	public String getHomePage(HttpServletRequest req) {
		req.setAttribute("Name", "Gokul");
		req.setAttribute("Age", 23);
		return "welcome";
	}
	*/

	/*
	// =========================================================================
	// APPROACH 9: Using HttpServletResponse directly (Bypassing ViewResolver)
	// =========================================================================
	// - Writes directly to the response output stream; no JSP or ViewResolver invoked.
	@RequestMapping("/home")
	public void getHomePage(HttpServletResponse res) throws Exception {
		res.setContentType("text/html");
		PrintWriter pw = res.getWriter();
		pw.println("<h1>User Info</h1><br><b>Name: Gokul</b><br><b>Age: 23</b>");
	}
	*/

}
