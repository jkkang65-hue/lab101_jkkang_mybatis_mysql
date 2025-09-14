package egovframework.example.sample.web;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import egovframework.example.sample.service.EgovSampleService;
import egovframework.example.sample.service.SampleDefaultVO;
import egovframework.rte.fdl.property.EgovPropertyService;
import egovframework.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;

@Controller
public class EgovSampleController {
	
	/** EgovSampleService */
	@Resource(name = "sampleService")
	EgovSampleService sampleService;

	/** EgovPropertyService */
	// @Autowired//(name = "propertiesService")
	@Resource(name = "propertiesService")
	EgovPropertyService propertiesService;
	//
	// public void setPropertiesService(EgovPropertyService propertiesService) {
	// 	this.propertiesService = propertiesService;
	// }

	@RequestMapping(value = "/egovSampleList.do")
	public String selectSampleList(
			@ModelAttribute("searchVO") SampleDefaultVO searchVO, ModelMap model)
			throws Exception {

//		System.out.println("Debug> propertiesService.getInt(\"pageUnit\") = "
//				+ propertiesService.getInt("pageUnit"));

		/** EgovPropertyService.sample */
		searchVO.setPageUnit(propertiesService.getInt("pageUnit"));
		searchVO.setPageSize(propertiesService.getInt("pageSize"));

		/** Paging setting */
		PaginationInfo paginationInfo = new PaginationInfo();

		paginationInfo.setCurrentPageNo(searchVO.getPageIndex());
		paginationInfo.setRecordCountPerPage(searchVO.getPageUnit());
		paginationInfo.setPageSize(searchVO.getPageSize());

		searchVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
		searchVO.setLastIndex(paginationInfo.getLastRecordIndex());
		searchVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());

		List<?> sampleList = sampleService.selectSampleList(searchVO);
		model.addAttribute("resultList", sampleList);

		int totCnt = sampleService.selectSampleListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);
		
//		System.out.println("Debug> totCnt : " + totCnt);
//		System.out.println("Debug> searchVO : " + searchVO);

		// return "sample/hello";
		return "sample/egovSampleList";
	}
}
